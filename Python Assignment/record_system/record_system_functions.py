from student_class import *
from address_class import *
from courses_enum import *


student_dict = {}
def add_student(name, age, course, zip, city, username):

    course = course.title()
    address = Address(zip, city)

    if username not in student_dict:
        if course in Courses:
            course = course.upper().replace(" ", "")
            student = Student(name, Courses[course], address)#Rename
            student_dict[username] = student.student_info() #Map username to student object instead of info
            return student_dict[username]

    return None

def display_student_record(username):
    if username in student_dict:
        return student_dict[username]
    return None

def display_student_courses(username):

    if username in student_dict:
        course_string = ""

        for index, courses in enumerate(student_dict[username]["course"]):
            if index > 0:
                course_string += ", "
            course_string += courses

        return course_string

    return None

def add_new_course(username, course):

    course = course.upper().replace(" ", "")
    course = Courses[course].value

    if username in student_dict and course not in student_dict[username]["course"]:
            student_dict[username]["course"].add(course)
            return student_dict[username]

    return None

def update_student_course(username, course_to_be_updated, new_course):

    course = course_to_be_updated.upper().replace(" ", "")
    course = Courses[course].value
    new_course = new_course.upper().replace(" ", "")
    if new_course != "":
        new_course = Courses[new_course].value

    if username in student_dict:
        if course in student_dict[username]["course"]:
            student_dict[username]["course"].remove(course)
            if new_course in student_dict[username]["course"]:
                return None
            if new_course != "":
                student_dict[username]["course"].add(new_course)
            return student_dict[username]

        return None

    return None

def display_student_zip(username):
    if username in student_dict:
        return student_dict[username]["address"]["zip_code"]
    return None

def display_student_city (username):
    if username in student_dict:
        return student_dict[username]["address"]["city"]
    return None

def number_of_students():
    return len(student_dict)

def update_student_record(username, field_to_update, new_value):
    field_to_update = field_to_update.lower()
    if username in student_dict:
        if field_to_update in student_dict[username]:
            student_dict[username][field_to_update] = new_value

        if field_to_update == "city" or field_to_update == "zip_code":
            student_dict[username]["address"][field_to_update] = new_value

        return student_dict[username]
    return None
#
# def is_valid_input(user_number):
#     if user_number.isdigit():
#         return int(user_number)
#     else:
#         return None

def is_valid_input(user_number):
    try:
        return int(user_number)
    except ValueError:
        return None
