import unittest
from birthday_drink import *

class MyTestCase(unittest.TestCase):
    def test_if_length_of_word_is_correct(self):
        actual = len_of_word("Weekend")
        expected = 7
        self.assertEqual(actual, expected)  # add assertion here

    def test_word_length_to_dictionary_key(self):
        words = ["cat", "dog", "elephant", "bar", "tiger"]
        actual = word_length_to_dictionary_key(words)
        expected = {3: ['cat', 'dog', 'bar'], 8: ['elephant'], 5: ['tiger']}
        self.assertEqual(actual, expected)

if __name__ == '__main__':
    unittest.main()
