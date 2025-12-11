package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class ViewUI {

	public ViewUI() {
		
		JFrame f=new JFrame("Astrisc.in");
		
		int x=80;
		int y=10;
		
		JLabel lb1=new JLabel("Name:- ");
		lb1.setBounds(x, y, 100, 20);
		
		JTextField tf1=new JTextField();
		tf1.setBounds(x+40, y, 100, 20);
		
		JButton btn=new JButton("Submit:- ");
		btn.setBounds(x+40, y+30, 80, 20);
		
		JLabel lb2=new JLabel("Welcome:- ");
		lb2.setBounds(x, y+60, 100, 20);
		
		btn.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent arg0) {
				
				String name= tf1.getText();
				
				lb2.setText("Welcome:-"+name);
				
			}
			
			
		});
		
		
		f.add(tf1);
		f.add(lb1);
		f.add(btn);
		f.add(lb2);
		
		f.setSize(320,180);
		f.setLayout(null);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
		
		
		
		
	}

}
