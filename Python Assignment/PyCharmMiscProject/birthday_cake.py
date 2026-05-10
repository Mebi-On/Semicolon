
def combine_dictionary_and_sum_duplicates(dict1, dict2):
    for key in dict1:
        for key2 in dict2:
            if key == key2:
                dict1[key] = dict1[key] + dict2[key2]
    dict2.update(dict1)
    return dict2

