import unittest
from tictactoe_functions import *


class TestTicTacToe(unittest.TestCase):

    def setUp(self):
        self.board = create_board([])


    def test_if_create_board_creates_board(self):
        expected = [
            [1, 2, 3],
            [4, 5, 6],
            [7, 8, 9]
        ]
        self.assertEqual(self.board, expected)


    def test_insert_value_x_into_board(self):
        actual = insert_value(1, self.board, 1)
        self.assertEqual(actual[0][0], "X")

    def test_insert_value_o_into_board(self):
        actual = insert_value(2, self.board, 2)
        self.assertEqual(actual[0][1], "O")

    def test_insert_value_invalid(self):
        actual = insert_value(99, self.board, 1)
        self.assertEqual(actual, self.board)  

 
    def test_valid_move_true(self):
        self.assertTrue(is_valid_move(self.board, 3))

    def test_valid_move_false(self):
        insert_value(3, self.board, 1)
        self.assertFalse(is_valid_move(self.board, 3))

    def test_row_win_condition(self):
        board = [
            ["x", "x", "x"],
            [4, 5, 6],
            [7, 8, 9]
        ]
        self.assertTrue(we_have_a_winner(board))

    def test_column_win_condition(self):
        board = [
            ["o", 2, 3],
            ["o", 5, 6],
            ["o", 8, 9]
        ]
        self.assertTrue(we_have_a_winner(board))

    def test_diagonal_win_condition(self):
        board = [
            ["x", 2, 3],
            [4, "x", 6],
            [7, 8, "x"]
        ]
        self.assertTrue(we_have_a_winner(board))

    def test_we_have_no_winner(self):
        board = [
            ["x", "o", "x"],
            ["x", "o", "o"],
            ["o", "x", "x"]
        ]
        self.assertFalse(we_have_a_tie(9 ,board))

