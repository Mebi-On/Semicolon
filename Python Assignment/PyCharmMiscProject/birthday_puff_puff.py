students = {
    "John": [70, 80, 98],
    "Musa": [55, 60, 99],
    "Ola": [75, 66, 50]
}

def student_grades(students):
    grades = {}
    for keys in students:
        total_score = 0
        subject_count = 0
        for scores in students[keys]:
            total_score += scores
            subject_count += 1
        grades[keys] = [total_score, round(total_score / subject_count, 2)]
    return grades


def display_highest_and_lowest_scoring_students(grades):
    highest = 0
    lowest = 1000
    highest_student = None
    lowest_student = None
    for keys in grades:
        totals = grades[keys][0]
        if totals > highest:
            highest = totals
            highest_student = keys
        if totals < lowest:
            lowest = totals
            lowest_student = keys
    return f"The highest score is {highest} by {highest_student} and the lowest score is {lowest} by {lowest_student}"

grades = student_grades(students)
print(display_highest_and_lowest_scoring_students(grades))