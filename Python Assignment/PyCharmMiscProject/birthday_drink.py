from typing import Any


def len_of_word(word):
    count = 0
    for _ in word:
        count += 1
    return count

# def word_length_to_dictionary_key(list_of_words):
#     dictionary = {}
#
#     for word in list_of_words:
#         key = len_of_word(word)
#
#         if key not in dictionary:
#             dictionary[key] = []
#
#         dictionary[key].append(word)
#
#     for key, value in dictionary.items():
#         if len(value) == 1:
#             dictionary[key] = value[0]
#
#     return dictionary


def word_length_to_dictionary_key(list_of_words):
    # dictionary = {}
    #
    # for word in list_of_words:
    #     # group = []
    #     # for item in list_of_words:
    #     #     if len_of_word(item) == len_of_word(word):
    #     #         group.append(item)
    #
    #     group = [item for item in list_of_words if len_of_word(item) == len_of_word(word)]# list compression
    #
    #     if len(group) <= 1:
    #         dictionary[len_of_word(word)] = word
    #     else:
    #         dictionary[len_of_word(word)] = group
    # return dictionary

    return {len_of_word(word): group_word(word, list_of_words) for word in list_of_words}


def group_word(word, list_of_words) -> list[Any]:
    group = [item for item in list_of_words if len_of_word(item) == len_of_word(word)]
    if len(group) == 1:
        return word
    return group

words = ["cat", "dog", "elephant", "bar", "tiger"]
print(word_length_to_dictionary_key(words))

