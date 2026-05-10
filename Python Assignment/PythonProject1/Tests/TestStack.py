import unittest
from Stack import Stack

class TestStack(unittest.TestCase):

    def test_push_adds_item_to_stack_and_pop_removes_last_item(self):
        stack = Stack()
        stack.push(10)
        stack.push(20)
        stack.push(30)
        self.assertEqual(stack.pop(), 30)
        self.assertEqual(stack.pop(), 20)
        self.assertEqual(stack.pop(), 10)

    def test_peek_returns_top_item(self):
        stack = Stack()
        stack.push(42)
        self.assertEqual(stack.peek(), 42)
        self.assertEqual(stack.size(), 1)
        stack.push(45)
        self.assertEqual(stack.peek(), 45)
        self.assertEqual(stack.size(), 2)

    def test_is_empty_returns_true_for_empty_stack(self):
        stack = Stack()
        self.assertTrue(stack.is_empty())

    def test_size_returns_correct_number_of_items(self):
        stack = Stack()
        stack.push(1)
        stack.push(2)
        stack.push(3)

        self.assertEqual(stack.size(), 3)


if __name__ == "__main__":
    unittest.main()