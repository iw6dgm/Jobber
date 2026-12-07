package it.deepnet.joshua.job;

import javax.swing.JFrame;

public class Console {
    public static String title(Object o) {
        String t = o.getClass().toString();
        if (t.contains("class"))
            t = t.substring(6);
        return t;
    }

    public static void setupClosing(JFrame frame) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void run(JFrame frame, int width, int height) {
        setupClosing(frame);
        frame.setSize(width, height);
        frame.setVisible(true);
        frame.setResizable(false);
    }
}