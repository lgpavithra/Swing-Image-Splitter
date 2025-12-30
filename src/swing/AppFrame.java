package swing;

import swing.panel.ImagePanel;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class AppFrame extends JFrame {
    public static final int FRAME_WIDTH = 500;
    public static final int FRAME_HEIGHT = 600;
    ImagePanel imgPanel;

    public AppFrame() {
        this.setBackground(Color.gray);
        this.setResizable(false);
        this.setTitle("Swing Image Splitter");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        JToolBar toolbar = new JToolBar();
        JButton btn1 = new JButton("Import image");
        btn1.setToolTipText("Click here to add an image");
        btn1.setBackground(Color.white);
        btn1.setIcon(new ImageIcon("resources/import_icon.png"));
        btn1.addActionListener(e->{
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files","png", "jpeg","jpg","gif"));
            int res = fileChooser.showOpenDialog(this);
            if (res==JFileChooser.APPROVE_OPTION){
                File selectedFile = fileChooser.getSelectedFile();
                imgPanel.changeImage(selectedFile);
            }

        });
        toolbar.add(btn1);
        toolbar.addSeparator();
        JButton btn2 = new JButton("Animate",new ImageIcon("resources/play_icon.png"));
        btn2.setToolTipText("Click here to Animate");
        btn2.setBackground(Color.ORANGE);
        btn2.addActionListener(e->{
            imgPanel.animate();
        });

        toolbar.add(btn2);
        toolbar.setFloatable(false);

        this.add(toolbar, BorderLayout.NORTH);


        imgPanel = new ImagePanel();
        imgPanel.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
        this.add(imgPanel);


        this.setLocationRelativeTo(null);
        this.pack();
        this.setVisible(true);

    }
}
