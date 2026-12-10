# 141_escape_room

Project Backlog: [https://docs.google.com/document/d/1zaMwCp2DuvtsxX-rZsGeFpuR7NEx-VBcB9YH-A-iTpI/edit?tab=t.0](url)

**Requirements**
1.  Actions That Update Score

    a. Basic Movement: Move 1 space (up, down, left, right) & increment score after each move.

    b. Jump Movement: Jump over a space (jump up, jump down, etc.).

    c. Pick Up Prize: Handle pickup and increment score.

    d. Spring a Trap: Check isTrap / springTrap and update score.

    e. Replay & Quit: replay displays score & step count before resetting; quit ends the game loop.
    
3. Commands & Java Standards

   a. Help Menu: Display all valid commands without changing the score.

   b. Invalid Input: Deduct points when an unrecognized command is entered.

   c. Java Constructs: Use .equals() for Strings, if / else if / else branches, a compound Boolean expression, and ++.

   d. Clean Code: Call static & non-static GameGUI methods, include clear comments, and avoid runtime errors.
