def get_digits(number):
    digit = []
    while number != 0:
        digit.insert(0, number % 10)
        number //= 10
    return digit


def is_prime(number):
    if number > 1:
        #return (index for index in range(2, number) if number % index == 0)
        for index in range(2, number):
            if number % index == 0:
                return False
        return True

def sum_list_elements(list_of_digits):
    return sum(list_of_digits)

def list_of_digits_that_sum_to_a_prime_numbers(list_of_numbers):
    return [number for number in list_of_numbers if is_prime(sum_list_elements(get_digits(number)))]

def is_perfect_square(number):
    return (number ** 0.5) % 1 == 0

def list_of_digits_that_sum_to_a_perfect_squares(list_of_numbers):
    return [numbers for numbers in list_of_numbers if is_perfect_square(sum_list_elements(get_digits(numbers)))]
