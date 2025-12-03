// package com.groot.ab;

// import java.awt.Button;
// import java.awt.Frame;

// public class Test {
//     public static void main(String[] args) {

//         Frame f = new Frame();
//         f.setTitle("My First App");

//         Button b = new Button("Click Me");
//         b.setBounds(100, 50, 100, 40);
//         f.add(b);

//         f.setLayout(null);
//         f.setVisible(true);
//         f.setSize(500, 500);
//     }
// }


import java.awt.Frame;
import java.awt.Label;
import java.awt.Color;

public class Test2 {
    public static void main(String[] args) {

        Frame f = new Frame();
        Label nameLabel = new Label();

        nameLabel.setBounds(100, 30, 100, 30);
        nameLabel.setBackground(Color.green);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setName("Your Name");
        nameLabel.setText("Your Name : ");
        nameLabel.setAlignment(Label.CENTER);

        f.add(nameLabel);

        f.setLayout(null);
        f.setVisible(true);
        f.setSize(500, 500);
    }
}