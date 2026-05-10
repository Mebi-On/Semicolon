import unittest
from contact_app_oop import *

class TestContactApp(unittest.TestCase):
    def test_number_verifyer_to_see_it_passes_an_none_existing_number(self):
        actual = number_verifyer("08012345999")
        expected = True
        self.assertEqual(actual, expected)
    def test_number_verifyer_to_see_it_fails_an_already_existing_number(self):
        actual = number_verifyer("08012345678")
        expected = False
        self.assertEqual(actual, expected)
    def test_if_add_new_contact_is_successfull(self):
        actual = add_new_contact()
    def test_if_add_new_contact_fails_with_alreasy_existiing_number(self):
