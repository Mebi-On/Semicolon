
def create_board(board):
    count = 0
    return [[count:= count + 1 for _ in range(3)]for _ in range(3)]
    

def display_board(board):
    count = 0
    print()
    for row in board:
        count += 1
        print(f"{row[0]} | {row[1]} | {row[2]}")
        if count < 3:
            print("---------")
    print()
    

def insert_value(user_number, board, turn):
    marker = "X" if turn % 2 != 0 else "O"
    
    for row_index, row in enumerate(board):
        if user_number in row:
            board[row_index][row.index(user_number)] = marker
            return board
    
    return board


def we_have_a_winner(board):
    return (
        #any[row[0] == row[1] == row[2] for row in board]) or
        True in [row[0] == row[1] == row[2] for row in board] or
        
        #any([board[0][column] == board[1][column] == board[2][column] for column in range(3)]) or
        True in [board[0][column] == board[1][column] == board[2][column] for column in range(3)] or
        
        (board[0][0] == board[1][1] == board[2][2]) or
        (board[0][2] == board[1][1] == board[2][0])
    )


def is_valid_move(board, user_number):
    return True in [user_number in row for row in board]
    

def is_valid_input(user_number):
    if user_number.isdigit():
        return int(user_number)
    else:
        return None


def we_have_a_tie(turn, board):
    return we_have_a_winner(board) == False and turn >= 10





