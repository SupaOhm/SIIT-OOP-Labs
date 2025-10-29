import java.awt.*;
import javax.swing.*;

public class Microwave extends JFrame {
	public Microwave(String t) {
		super(t);
		MicrowaveComponents();
		setSize(550,250);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public void MicrowaveComponents() {
		JPanel panel01_MicrowaveLayout = new JPanel();
		JPanel panel02_MicrowaveLayout = new JPanel();
		panel01_MicrowaveLayout.setLayout(new BorderLayout());
		panel02_MicrowaveLayout.setLayout(new GridLayout(4,3));
		JTextField textfield_TimeDisplay = new JTextField("Microwave Time Display");
		panel01_MicrowaveLayout.add(textfield_TimeDisplay,BorderLayout.NORTH);
		for(int i=1;i<10;i++) {
			panel02_MicrowaveLayout.add(new JButton(i+""));
		}
		panel02_MicrowaveLayout.add(new JButton("Stop"));
		panel02_MicrowaveLayout.add(new JButton("0"));
		panel02_MicrowaveLayout.add(new JButton("Start"));
		panel01_MicrowaveLayout.add(panel02_MicrowaveLayout);
		add(panel01_MicrowaveLayout,BorderLayout.EAST);
		add(new JButton("Food to be placed here"),BorderLayout.CENTER);
	}
}