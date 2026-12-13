from collections import deque
import random

import numpy as np


class GameExperience(object):

    def __init__(self, model, target_model, max_memory=1000, discount=0.95):
        self.model = model
        self.target_model = target_model
        self.max_memory = max_memory
        self.discount = discount

        # Automatically removes the oldest experience
        # when replay memory reaches its maximum size.
        self.memory = deque(maxlen=max_memory)

        self.num_actions = model.output_shape[-1]

    def remember(self, episode):
        """
        Store one experience in replay memory.

        episode:
        [
            current_state,
            action,
            reward,
            next_state,
            game_over,
            valid_next_actions
        ]
        """
        self.memory.append(episode)

    def predict(self, envstate):
        """
        Predict Q-values for the current environment state.
        """
        envstate = np.asarray(
            envstate,
            dtype=np.float32
        )

        if envstate.ndim == 1:
            envstate = np.expand_dims(
                envstate,
                axis=0
            )

        return self.model(
            envstate,
            training=False
        ).numpy()[0]

    def sample(self, batch_size=32):
        """
        Randomly sample experiences from replay memory.
        """
        if len(self.memory) == 0:
            raise ValueError(
                "Replay memory is empty."
            )

        sample_size = min(
            batch_size,
            len(self.memory)
        )

        return random.sample(
            list(self.memory),
            sample_size
        )

    def get_data(self, batch_size=32):
        """
        Build training inputs and Q-learning targets.

        Future reward calculations only consider
        legal actions available in the next state.
        """
        if self.model is None or self.target_model is None:
            raise ValueError(
                "Both model and target_model must be provided."
            )

        batch = self.sample(batch_size)

        actual_batch_size = len(batch)
        env_size = batch[0][0].shape[1]

        inputs = np.zeros(
            (actual_batch_size, env_size),
            dtype=np.float32
        )

        targets = np.zeros(
            (actual_batch_size, self.num_actions),
            dtype=np.float32
        )

        states = np.vstack(
            [experience[0] for experience in batch]
        )

        next_states = np.vstack(
            [experience[3] for experience in batch]
        )

        current_q_values = self.model(
            states,
            training=False
        ).numpy()

        next_q_values = self.target_model(
            next_states,
            training=False
        ).numpy()

        for i, experience in enumerate(batch):

            (
                state,
                action,
                reward,
                next_state,
                game_over,
                valid_next_actions
            ) = experience

            inputs[i] = state
            targets[i] = current_q_values[i]

            if game_over:
                targets[i, action] = reward

            elif valid_next_actions:
                best_future_reward = max(
                    next_q_values[i][a]
                    for a in valid_next_actions
                )

                targets[i, action] = (
                    reward
                    + self.discount * best_future_reward
                )

            else:
                # No legal future moves
                targets[i, action] = reward

        return inputs, targets