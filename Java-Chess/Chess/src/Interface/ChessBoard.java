package Interface;

import javax.swing.*;

public class ChessBoard {


    public static void main(String[] args) {
        JFrame frame = new JFrame();
        JTextField text = new JTextField("Chess Board");

        frame.add(text);

        frame.setSize(600,700);
        frame.setVisible(true);
    }
}
