import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe {

    int boardWidth = 600;
    int boardHeight = 650;

    JFrame frame = new JFrame("TIC TAC TOE");

    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton[][] board = new JButton[3][3];

    String playerX = "X";
    String playerO = "O";
    String currentPlayer = playerX;

    boolean gameOver = false;
    int turns = 0;


    TicTacToe() {

        // Frame settings
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());


        // Top label
        textLabel.setBackground(Color.DARK_GRAY);
        textLabel.setForeground(Color.WHITE);
        textLabel.setFont(new Font("Arial", Font.BOLD, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic-Tac-Toe");
        textLabel.setOpaque(true);


        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);

        frame.add(textPanel, BorderLayout.NORTH);


        // Board
        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.WHITE);

        frame.add(boardPanel, BorderLayout.CENTER);


        // Create buttons
        for (int r = 0; r < 3; r++) {

            for (int c = 0; c < 3; c++) {


                JButton tile = new JButton();

                board[r][c] = tile;

                boardPanel.add(tile);


                tile.setBackground(Color.DARK_GRAY);
                tile.setForeground(Color.GREEN);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);


                tile.addActionListener(new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {


                        if (gameOver) {
                            return;
                        }


                        JButton tile = (JButton)e.getSource();


                        if (tile.getText().equals("")) {


                            tile.setText(currentPlayer);

                            turns++;

                            checkWinner();


                            if (!gameOver) {

                                currentPlayer = currentPlayer.equals(playerX)
                                        ? playerO
                                        : playerX;


                                textLabel.setText(currentPlayer + "'s turn");

                            }

                        }

                    }

                });

            }

        }


    }



    void checkWinner() {


        // Horizontal check

        for (int r = 0; r < 3; r++) {


            if (board[r][0].getText().equals("")) {
                continue;
            }


            if (board[r][0].getText().equals(board[r][1].getText())
                    &&
                    board[r][1].getText().equals(board[r][2].getText())) {


                for (int i = 0; i < 3; i++) {

                    setWinner(board[r][i]);

                }


                gameOver = true;

                return;

            }

        }



        // Vertical check

        for (int c = 0; c < 3; c++) {


            if (board[0][c].getText().equals("")) {
                continue;
            }


            if (board[0][c].getText().equals(board[1][c].getText())
                    &&
                    board[1][c].getText().equals(board[2][c].getText())) {


                for (int i = 0; i < 3; i++) {

                    setWinner(board[i][c]);

                }


                gameOver = true;

                return;

            }

        }



        // Main diagonal

        if (!board[0][0].getText().equals("")
                &&
                board[0][0].getText().equals(board[1][1].getText())
                &&
                board[1][1].getText().equals(board[2][2].getText())) {


            for (int i = 0; i < 3; i++) {

                setWinner(board[i][i]);

            }


            gameOver = true;

            return;

        }



        // Anti diagonal

        if (!board[0][2].getText().equals("")
                &&
                board[0][2].getText().equals(board[1][1].getText())
                &&
                board[1][1].getText().equals(board[2][0].getText())) {


            setWinner(board[0][2]);
            setWinner(board[1][1]);
            setWinner(board[2][0]);


            gameOver = true;

            return;

        }



        // Draw

        if (turns == 9) {


            for (int r = 0; r < 3; r++) {

                for (int c = 0; c < 3; c++) {

                    setTie(board[r][c]);

                }

            }


            gameOver = true;

        }


    }



    void setWinner(JButton tile) {


        tile.setForeground(Color.GREEN);
        tile.setBackground(Color.GRAY);

        textLabel.setText(currentPlayer + " is the winner!");

    }



    void setTie(JButton tile) {


        tile.setForeground(Color.ORANGE);
        tile.setBackground(Color.GRAY);

        textLabel.setText("It's a Tie!");

    }



    public static void main(String[] args) {

        new TicTacToe();

    }

}