import unittest
from Queue import Queue


class TestQueue(unittest.TestCase):

    def test_enqueue_adds_item_to_queue(self):
        queue = Queue()
        queue.enqueue(10)

        self.assertEqual(queue.display(), [10])

    def test_dequeue_removes_first_item(self):
        queue = Queue()
        queue.enqueue(10)
        queue.enqueue(20)

        removed_item = queue.dequeue()

        self.assertEqual(removed_item, 10)
        self.assertEqual(queue.display(), [20])

    def test_peek_returns_front_item(self):
        queue = Queue()
        queue.enqueue(50)

        self.assertEqual(queue.peek(), 50)

    def test_is_empty_returns_true_for_empty_queue(self):
        queue = Queue()

        self.assertTrue(queue.is_empty())

    def test_size_returns_correct_number_of_items(self):
        queue = Queue()
        queue.enqueue(1)
        queue.enqueue(2)
        queue.enqueue(3)

        self.assertEqual(queue.size(), 3)


if __name__ == "__main__":
    unittest.main()