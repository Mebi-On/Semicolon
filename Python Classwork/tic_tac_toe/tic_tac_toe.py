

board =[]
def create_board(board):
    x = 0
    return [[x:= x + 1 for num in range(3)]for num in range(3)]
    

board = create_board(board)

def display_board(board):
    for _, numbers in enumerate(board):
        print(numbers)
    print()

display_board(board)

def insert_value(user_number, board, turn):
    marker = "x" if turn % 2 != 0 else "o"
    
    for row_index, row in enumerate(board):
        if user_number in row:
            column_index = row.index(user_number)
            board[row_index][column_index] = marker
            return board
    
    return board

board = insert_value(2, board, 1)
display_board(board)
board = insert_value(5, board, 3)
display_board(board)
board = insert_value(8, board, 5)
display_board(board)


def we_have_a_winner(board):
    for row in board:
        if row[0] == row[1] == row[2]:
            return True
    for column in range(3):
        if board[0][column] == board[1][column] == board[2][column]:
            return True

    if board[0][0] == board[1][1] == board[2][2]:
        return True

    if board[0][2] == board[1][1] == board[2][0]:
        return True
    return False



#print(we_have_a_winner(board))

def we_have_a_winner(board):
    return (
        any(row[0] == row[1] == row[2] for row in board) or
        any(board[0][column] == board[1][column] == board[2][column] for column in range(3)) or
        (board[0][0] == board[1][1] == board[2][2]) or
        (board[0][2] == board[1][1] == board[2][0])
        )

print(we_have_a_winner(board))


def is_valid_move(board, user_number):
    return any (user_number in row for row in board)
    


print("is 5 a valid move")
print(is_valid_move(board, 5))

print("is 3 a valid move")
print(is_valid_move(board, 3)) 



















