from tictactoe_functions import *

def play_tictactoe_menu():
    continue_main_loop = True
    while continue_main_loop:
        print("""
===TICTACTOE===
1. Play Game
0. Quit
""", end = "")
        main_menu_choice = input()
        main_menu_choice = is_valid_input(main_menu_choice)

        if main_menu_choice == None:
            print("Error, Enter a valid number")
            
        else:
            match main_menu_choice:
                case 1:
                    print("Game Started")
                    board = [[], [], []]
                    board = create_board (board)
                    turn = 1
                    winner_found = False
                    
                    while (winner_found == False and turn < 10):
                        player = "X" if turn % 2 != 0 else "O"
                        user_number = input(f"Its player {player} turn, Enter a number 1 - 9: ")
                        user_number = is_valid_input(user_number)

                        if user_number == None:
                            print("Error, Enter a valid number")
                            
                        
                        if is_valid_move(board, user_number) == True:
                            insert_value(user_number, board, turn)
                            display_board(board)
                            turn += 1
                            
                            if we_have_a_winner(board) == True:
                                winner_found = True
                                print(f"Winner!! Player {player} Won!")
                                continue_main_loop = False
                            
                            if we_have_a_tie(turn, board) == True:
                                    print ("Tie!!")
                                    continue_main_loop = False
                        else: (print("Invlaid selection try again"))
                        
                case 0:
                    print("Exiting Game. Bye!!!")
                    break
                case _:
                    print("Invalid choice. Please try again.")

play_tictactoe_menu()
