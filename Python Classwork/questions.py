from functools import reduce

def square_list_values(numbers):
    return numbers ** 2
val = [1,2,3,4,5]
print(list(map(square_list_values, val)))


def len_of_words_in_list(words):
    return len(words)

words = ["Banana", "Grape", "Orange", "Pawpaw", "Watermelon"]
print(list(map(len_of_words_in_list, words)))
    

def is_even(number):
    if number % 2 == 0:
        return True
    return False

numbers  = [1,2,3,4,5,6]
print(list(filter(is_even, numbers)))

def length_of_word_greater_than_five(word):
    if len(word) > 5:
        return True
    return False

words = ["apple","banana", "kiwi", "grapes","cherry"]
print(list(filter(length_of_word_greater_than_five, words)))


def concatenated_list_into_single_string_with_hyphen(accumulator, element):
    return  accumulator + "-" + element

words = ["I", "Love", "Python", "Snacks"]
result = reduce(concatenated_list_into_single_string_with_hyphen, words)
print(result)
