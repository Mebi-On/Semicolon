my_tuple = ("r", "a", "c")

count = 0
for _ in my_tuple:
    count += 1
print(count)

string_result = ""
for index in range(len(my_tuple) - 1 , -1, -1):
    string_result += my_tuple[index]
print(string_result)
