my_set = {1, 5, 6, 2, 5, 1, 3, 4}
count = 0
{count:=  count + 1 for numbers in my_set}
print(count)

print(len(my_set))


my_list = [1,2 ,3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 23, 12]
result_set = set()

def isPrime(numbers):
    if numbers < 2:
        return False
    for number in range(2, numbers):
        if numbers % number == 0:
            return False
    return True

for numbers in my_list:
    if isPrime(numbers):
        result_set.add(numbers)
print(result_set)


# {numbers for numbers in my_list if numbers }