package bound.property.concept;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

/**
 *
 * @author kongd
 */
public class BoundProperty {
    public static void main(String[] args) {
        LiveScoreBean liveScore = new LiveScoreBean();
        Subscriber observer1 = new Subscriber();
        Subscriber observer2 = new Subscriber();

        liveScore.addPropertyChangeListener(observer1);
        liveScore.addPropertyChangeListener(observer2);

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter Score ");
            String in = scanner.nextLine();
            while (!in.isEmpty()) {
                liveScore.setScoreLine(in);
                System.out.print("Enter Score ");
                in = scanner.nextLine();
            }
        }
    }
    
}
