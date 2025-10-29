import java.awt.*;
import javax.swing.*;

public class AdjustPanel extends JPanel{

	public AdjustPanel(String centerText) {
		setLayout(new FlowLayout());
		JButton button_Less = new JButton("<<");
		JButton button_Center = new JButton(centerText);
		JButton button_More = new JButton(">>");
		add(button_Less);
		add(button_Center);
		add(button_More);
	}
}