import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.util.Random;

public class TicTacToe implements ActionListener {

    Random random = new Random();
    JFrame frame = new JFrame();
    JPanel title_panel = new JPanel();
    JPanel button_panel = new JPanel();
    JLabel textfield = new JLabel();
    JButton[] buttons = new JButton[21];
    boolean player1_turn;
    int player2_score = 0;
    int player1_score = 0;

    TicTacToe() {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
        frame.getContentPane().setBackground(new Color(50, 50, 50));
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);

        textfield.setBackground(new Color(25, 25, 25));
        textfield.setForeground(new Color(25, 255, 0));
        textfield.setFont(new Font("Ink Free", Font.BOLD, 75));
        textfield.setHorizontalAlignment(JLabel.CENTER);
        textfield.setText("Tic-Tac-Toe");
        textfield.setOpaque(true);

        title_panel.setLayout(new BorderLayout());
        title_panel.setBounds(0, 0, 800, 100);

        button_panel.setLayout(new GridLayout(3, 7)); // Adjusted for 21 buttons
        button_panel.setBackground(new Color(150, 150, 150));

        for (int i = 0; i < 21; i++) {
            buttons[i] = new JButton();
            button_panel.add(buttons[i]);
            buttons[i].setFont(new Font("Roboto", Font.BOLD, 20));
            buttons[i].setFocusable(false);
            buttons[i].addActionListener(this);
        }

        title_panel.add(textfield);
        frame.add(title_panel, BorderLayout.NORTH);
        frame.add(button_panel);

        firstTurn();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        for (int i = 0; i < 21; i++) {
            if (e.getSource() == buttons[i] && player1_turn) {

                if (buttons[i].getText().isEmpty()) {
                    buttons[i].setForeground(new Color(255, 0, 0));
                    buttons[i].setText("X");
                    player1_turn = false;
                    textfield.setText("O's Turn");

                    check(); // Check if Player 1 wins
                    isBoardFull();

                    // AI moves automatically after Player 1
                    if (!check()) {
                        aiMove();
                    }
                }
                return;
            }
        }

    }

    public void firstTurn() {
        // Ensure all buttons start as empty
        for (int i = 0; i < 21; i++) {
            buttons[i].setText(""); // Clear text at the beginning
            buttons[i].setEnabled(true); // Make sure buttons are clickable
        }

        if (random.nextInt(2) == 0) {
            player1_turn = true;
            textfield.setText("X's Turn");
        } else {
            player1_turn = false;
            textfield.setText("O's Turn");
            aiMove(); // AI moves first if it starts
        }
    }

    public void aiMove() {
        if (isBoardFull()) return; // Stop AI if the board is already full

        int index;
        do {
            index = random.nextInt(21); // Pick a random empty spot
        } while (!buttons[index].getText().isEmpty());

        buttons[index].setText("O");
        buttons[index].setForeground(Color.BLUE);
        player1_turn = true;
        textfield.setText("X's Turn");

        check(); // Check if AI wins
        if (isBoardFull()) declare_winner(); // Only declare winner if full
    }

    public boolean check() {
        //check X win conditions
        // Row 1 (buttons 0 to 6)
        if (buttons[0].getText() == "X" && buttons[1].getText() == "X" && buttons[2].getText() == "X") {
            xWins(0, 1, 2);
        }
        if (buttons[1].getText() == "X" && buttons[2].getText() == "X" && buttons[3].getText() == "X") {
            xWins(1, 2, 3);
        }
        if (buttons[2].getText() == "X" && buttons[3].getText() == "X" && buttons[4].getText() == "X") {
            xWins(2, 3, 4);
        }
        if (buttons[3].getText() == "X" && buttons[4].getText() == "X" && buttons[5].getText() == "X") {
            xWins(3, 4, 5);
        }
        if (buttons[4].getText() == "X" && buttons[5].getText() == "X" && buttons[6].getText() == "X") {
            xWins(4, 5, 6);
        }
        // second row
        if (
                (buttons[8].getText() == "X") &&
                        (buttons[9].getText() == "X") &&
                        (buttons[10].getText() == "X")
        ) {
            xWins(8, 9, 10);
        }

        if (
                (buttons[9].getText() == "X") &&
                        (buttons[10].getText() == "X") &&
                        (buttons[11].getText() == "X")
        ) {
            xWins(9, 10, 11);
        }
        if (
                (buttons[10].getText() == "X") &&
                        (buttons[11].getText() == "X") &&
                        (buttons[12].getText() == "X")
        ) {
            xWins(10, 11, 12);
        }
        if (
                (buttons[11].getText() == "X") &&
                        (buttons[12].getText() == "X") &&
                        (buttons[13].getText() == "X")
        ) {
            xWins(11, 12, 13);
        }
        if (
                (buttons[12].getText() == "X") &&
                        (buttons[13].getText() == "X") &&
                        (buttons[14].getText() == "X")
        ) {
            xWins(12, 13, 14);
        }
        if (
                (buttons[13].getText() == "X") &&
                        (buttons[14].getText() == "X") &&
                        (buttons[15].getText() == "X")
        ) {
            xWins(13, 14, 15);
        }


        // Row 3 (buttons 16 to 20)
        if (buttons[16].getText() == "X" && buttons[17].getText() == "X" && buttons[18].getText() == "X") {
            xWins(16, 17, 18);
        }
        if (buttons[17].getText() == "X" && buttons[18].getText() == "X" && buttons[19].getText() == "X") {
            xWins(17, 18, 19);
        }
        if (buttons[18].getText() == "X" && buttons[19].getText() == "X" && buttons[20].getText() == "X") {
            xWins(18, 19, 20);
        }


        // verticals
        if (buttons[0].getText() == "X" && buttons[7].getText() == "X" && buttons[14].getText() == "X") {
            xWins(0, 7, 14);
        }

        if (buttons[1].getText() == "X" && buttons[8].getText() == "X" && buttons[15].getText() == "X") {
            xWins(1, 8, 15);
        }

        if (buttons[2].getText() == "X" && buttons[9].getText() == "X" && buttons[16].getText() == "X") {
            xWins(2, 9, 16);
        }

        if (buttons[3].getText() == "X" && buttons[10].getText() == "X" && buttons[17].getText() == "X") {
            xWins(3, 10, 17);
        }

        if (buttons[4].getText() == "X" && buttons[11].getText() == "X" && buttons[18].getText() == "X") {
            xWins(4, 11, 18);
        }

        if (buttons[5].getText() == "X" && buttons[12].getText() == "X" && buttons[19].getText() == "X") {
            xWins(5, 12, 19);
        }

        if (buttons[6].getText() == "X" && buttons[13].getText() == "X" && buttons[20].getText() == "X") {
            xWins(6, 13, 20);
        }

        // Diagonals
        // Top-left to bottom-right diagonals
        if (buttons[0].getText() == "X" && buttons[8].getText() == "X" && buttons[16].getText() == "X") {
            xWins(0, 8, 16);
        }
        if (buttons[1].getText() == "X" && buttons[9].getText() == "X" && buttons[17].getText() == "X") {
            xWins(1, 9, 17);
        }
        if (buttons[2].getText() == "X" && buttons[10].getText() == "X" && buttons[18].getText() == "X") {
            xWins(2, 10, 18);
        }
        if (buttons[3].getText() == "X" && buttons[11].getText() == "X" && buttons[19].getText() == "X") {
            xWins(3, 11, 19);
        }
        if (buttons[4].getText() == "X" && buttons[12].getText() == "X" && buttons[20].getText() == "X") {
            xWins(4, 12, 20);
        }

// Top-right to bottom-left diagonals
        if (buttons[6].getText() == "X" && buttons[12].getText() == "X" && buttons[18].getText() == "X") {
            xWins(6, 12, 18);
        }
        if (buttons[5].getText() == "X" && buttons[11].getText() == "X" && buttons[17].getText() == "X") {
            xWins(5, 11, 17);
        }
        if (buttons[4].getText() == "X" && buttons[10].getText() == "X" && buttons[16].getText() == "X") {
            xWins(4, 10, 16);
        }
        if (buttons[3].getText() == "X" && buttons[9].getText() == "X" && buttons[15].getText() == "X") {
            xWins(3, 9, 15);
        }
        if (buttons[2].getText() == "X" && buttons[8].getText() == "X" && buttons[14].getText() == "X") {
            xWins(2, 8, 14);
        }

// Custom diagonal (1, 9, 12)
        if (buttons[1].getText() == "X" && buttons[9].getText() == "X" && buttons[12].getText() == "X") {
            xWins(1, 9, 12);
        }

        // Horizontal checks for "O"
        if (buttons[0].getText() == "O" && buttons[1].getText() == "O" && buttons[2].getText() == "O") {
            oWins(0, 1, 2);
        }
        if (buttons[1].getText() == "O" && buttons[2].getText() == "O" && buttons[3].getText() == "O") {
            oWins(1, 2, 3);
        }
        if (buttons[2].getText() == "O" && buttons[3].getText() == "O" && buttons[4].getText() == "O") {
            oWins(2, 3, 4);
        }
        if (buttons[3].getText() == "O" && buttons[4].getText() == "O" && buttons[5].getText() == "O") {
            oWins(3, 4, 5);
        }
        if (buttons[4].getText() == "O" && buttons[5].getText() == "O" && buttons[6].getText() == "O") {
            oWins(4, 5, 6);
        }

// second row
        if (buttons[8].getText() == "O" && buttons[9].getText() == "O" && buttons[10].getText() == "O") {
            oWins(8, 9, 10);
        }
        if (buttons[9].getText() == "O" && buttons[10].getText() == "O" && buttons[11].getText() == "O") {
            oWins(9, 10, 11);
        }
        if (buttons[10].getText() == "O" && buttons[11].getText() == "O" && buttons[12].getText() == "O") {
            oWins(10, 11, 12);
        }
        if (buttons[11].getText() == "O" && buttons[12].getText() == "O" && buttons[13].getText() == "O") {
            oWins(11, 12, 13);
        }
        if (buttons[12].getText() == "O" && buttons[13].getText() == "O" && buttons[14].getText() == "O") {
            oWins(12, 13, 14);
        }
        if (buttons[13].getText() == "O" && buttons[14].getText() == "O" && buttons[15].getText() == "O") {
            oWins(13, 14, 15);
        }

// Row 3 (buttons 16 to 20)
        if (buttons[16].getText() == "O" && buttons[17].getText() == "O" && buttons[18].getText() == "O") {
            oWins(16, 17, 18);
        }
        if (buttons[17].getText() == "O" && buttons[18].getText() == "O" && buttons[19].getText() == "O") {
            oWins(17, 18, 19);
        }
        if (buttons[18].getText() == "O" && buttons[19].getText() == "O" && buttons[20].getText() == "O") {
            oWins(18, 19, 20);
        }

// Vertical checks for "O"
        if (buttons[0].getText() == "O" && buttons[7].getText() == "O" && buttons[14].getText() == "O") {
            oWins(0, 7, 14);
        }
        if (buttons[1].getText() == "O" && buttons[8].getText() == "O" && buttons[15].getText() == "O") {
            oWins(1, 8, 15);
        }
        if (buttons[2].getText() == "O" && buttons[9].getText() == "O" && buttons[16].getText() == "O") {
            oWins(2, 9, 16);
        }
        if (buttons[3].getText() == "O" && buttons[10].getText() == "O" && buttons[17].getText() == "O") {
            oWins(3, 10, 17);
        }
        if (buttons[4].getText() == "O" && buttons[11].getText() == "O" && buttons[18].getText() == "O") {
            oWins(4, 11, 18);
        }
        if (buttons[5].getText() == "O" && buttons[12].getText() == "O" && buttons[19].getText() == "O") {
            oWins(5, 12, 19);
        }
        if (buttons[6].getText() == "O" && buttons[13].getText() == "O" && buttons[20].getText() == "O") {
            oWins(6, 13, 20);
        }

// Diagonals for "O"
// Top-left to bottom-right diagonals
        if (buttons[0].getText() == "O" && buttons[8].getText() == "O" && buttons[16].getText() == "O") {
            oWins(0, 8, 16);
        }
        if (buttons[1].getText() == "O" && buttons[9].getText() == "O" && buttons[17].getText() == "O") {
            oWins(1, 9, 17);
        }
        if (buttons[2].getText() == "O" && buttons[10].getText() == "O" && buttons[18].getText() == "O") {
            oWins(2, 10, 18);
        }
        if (buttons[3].getText() == "O" && buttons[11].getText() == "O" && buttons[19].getText() == "O") {
            oWins(3, 11, 19);
        }
        if (buttons[4].getText() == "O" && buttons[12].getText() == "O" && buttons[20].getText() == "O") {
            oWins(4, 12, 20);
        }

// Top-right to bottom-left diagonals
        if (buttons[6].getText() == "O" && buttons[12].getText() == "O" && buttons[18].getText() == "O") {
            oWins(6, 12, 18);
        }
        if (buttons[5].getText() == "O" && buttons[11].getText() == "O" && buttons[17].getText() == "O") {
            oWins(5, 11, 17);
        }
        if (buttons[4].getText() == "O" && buttons[10].getText() == "O" && buttons[16].getText() == "O") {
            oWins(4, 10, 16);
        }
        if (buttons[3].getText() == "O" && buttons[9].getText() == "O" && buttons[15].getText() == "O") {
            oWins(3, 9, 15);
        }
        if (buttons[2].getText() == "O" && buttons[8].getText() == "O" && buttons[14].getText() == "O") {
            oWins(2, 8, 14);
        }

// Custom diagonal (1, 9, 12)
        if (buttons[1].getText() == "O" && buttons[9].getText() == "O" && buttons[12].getText() == "O") {
            oWins(1, 9, 12);
        }

        return false;
    }

    public void oWins(int a, int b, int c) {
        buttons[a].setBackground(Color.yellow);
        buttons[b].setBackground(Color.yellow);
        buttons[c].setBackground(Color.yellow);

        player2_score += 1; // Increment O's score
    }

    public void xWins(int a, int b, int c) {
        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        player1_score += 1; // Increment X's score
    }

    public boolean isBoardFull() {
        for (int i = 0; i < 21; i++) {
            if (buttons[i].getText().isEmpty()) {
                return false; // If any button is empty, board is NOT full
            }
        }
        return true; // Board is full if we reach here
    }

    public void declare_winner() {
        if (player1_score > player2_score) {
            textfield.setText("X has won!");
        } else if (player2_score > player1_score) {
            textfield.setText("O has won!");
        } else {
            textfield.setText("It's a Draw!");
        }

        // Disable all buttons after displaying the result
        for (int i = 0; i < 21; i++) {
            buttons[i].setEnabled(false);
        }
    }

    public static void main(String[] args) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        TicTacToe ticTacToe = new TicTacToe();
    }
}
