package petradiobuttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetRadioButtons extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel picture;

    public PetRadioButtons() {

        setTitle("Pet Radio Buttons");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        ButtonGroup pets = new ButtonGroup();
        pets.add(bird);
        pets.add(cat);
        pets.add(dog);
        pets.add(rabbit);
        pets.add(pig);

        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);

        picture = new JLabel();
        add(picture);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String pet = e.getActionCommand();

        switch (pet) {

            case "Bird":
                picture.setIcon(new ImageIcon("images/bird.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Bird");
                break;

            case "Cat":
                picture.setIcon(new ImageIcon("images/cat.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Cat");
                break;

            case "Dog":
                picture.setIcon(new ImageIcon("images/dog.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Dog");
                break;

            case "Rabbit":
                picture.setIcon(new ImageIcon("images/rabbit.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Rabbit");
                break;

            case "Pig":
                picture.setIcon(new ImageIcon("images/pig.jpg"));
                JOptionPane.showMessageDialog(this, "You selected Pig");
                break;

            default:
                JOptionPane.showMessageDialog(this, "No pet selected!");
        }
    }

    public static void main(String[] args) {
        new PetRadioButtons();
    }
}