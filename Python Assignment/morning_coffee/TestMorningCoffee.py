import unittest
from morning_coffee import *

class MyTestCase(unittest.TestCase):

    def test_get_digit(self):
        self.assertEqual([2, 3], get_digits(23))
        self.assertEqual([5, 6], get_digits(56))
        self.assertEqual([5, 4], get_digits(54))

    def test_is_prime_with_known_prime_numbers(self):
        actual = True
        self.assertEqual(actual, is_prime(2))
        self.assertEqual(actual, is_prime(3))
        self.assertEqual(actual, is_prime(5))
        self.assertEqual(actual, is_prime(11))

    def test_is_prime_with_none_prime_numbers(self):
        actual = False
        self.assertEqual(actual, is_prime(6))
        self.assertEqual(actual, is_prime(8))
        self.assertEqual(actual, is_prime(22))

    def test_sum_list_elements(self):
        self.assertEqual(5, sum_list_elements([2, 3]))
        self.assertEqual(11, sum_list_elements([5, 6]))
        self.assertEqual(9, sum_list_elements([5, 4]))

    def test_is_perfect_square_with_known_perfect_squares(self):
        actual = True
        self.assertEqual(actual, is_perfect_square(4))
        self.assertEqual(actual, is_perfect_square(9))
        self.assertEqual(actual, is_perfect_square(25))

    def test_is_perfect_square_with_none_perfect_squares(self):
        actual = False
        self.assertEqual(actual, is_perfect_square(2))
        self.assertEqual(actual, is_perfect_square(5))
        self.assertEqual(actual, is_perfect_square(7))

    def test_list_of_digits_that_sum_to_a_prime_numbers(self):
        actual = [23, 56, 89, 32]
        input = [23, 56, 54, 89, 90, 79, 72, 32]
        self.assertEqual(actual, list_of_digits_that_sum_to_a_prime_numbers(input))

    def test_list_of_digits_that_sum_to_a_perfect_squares(self):
        actual = [54, 90, 79, 72]
        input = [23, 56, 54, 89, 90, 79, 72, 32]
        self.assertEqual(actual, list_of_digits_that_sum_to_a_perfect_squares(input))


if __name__ == '__main__':
    unittest.main()
