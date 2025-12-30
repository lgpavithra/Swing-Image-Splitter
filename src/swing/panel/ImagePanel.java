package swing.panel;

import model.Coordinate;
import swing.AppFrame;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;


import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class ImagePanel extends JPanel {

    //defining size of the destination frame.
    private final int imageDrawingFrameW = 400;//The gap between parts
    private int partGap = 10;
    private int imageDrawingFrameH;

    //define details of the image to be split
    private BufferedImage bi;
    private int imgW;
    private int imgH;
    private Coordinate[] c1Des;
    private Coordinate[] c2Des;
    private Coordinate[] c1Res;
    private Coordinate[] c2Res;

    public ImagePanel() {
        this.setBackground(Color.BLACK);

        try {
            bi = ImageIO.read(new File("resources/vomit.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        imageConfig();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;

        System.out.println(Arrays.asList(c1Des));
        System.out.println(Arrays.asList(c2Des));
        System.out.println(Arrays.asList(c1Res));
        System.out.println(Arrays.asList(c2Res));

        for (int i = 0; i < 4; i++) {
            g2d.drawImage(bi,
                    c1Des[i].x, c1Des[i].y, c2Des[i].x, c2Des[i].y,
                    c1Res[i].x, c1Res[i].y, c2Res[i].x, c2Res[i].y,
                    null);
        }


    }

    private void imageConfig() {
        if (bi == null) return;
        //getting the real image dimensions
        imgW = bi.getWidth();
        imgH = bi.getHeight();

        //Calculate image frame's height as proportionate to the real image;
        imageDrawingFrameH = imgH * imageDrawingFrameW / imgW;

        //Defining measurements for 4 parts of split
        int desX1, desY1, desX2, desY2;
        int resX1, resY1, resX2, resY2;
        int framePartW = imageDrawingFrameW / 2;
        int framePartH = imageDrawingFrameH / 2;
        int imgPartW = imgW / 2;
        int imgPartH = imgH / 2;

        //Centering
            /*
            Half of the partGap is also subtracted from the margin left and top to fix the destruction of margin right and bottom
            * */
        int leftMargin = (AppFrame.FRAME_WIDTH > imageDrawingFrameW) ? Math.round((AppFrame.FRAME_WIDTH - imageDrawingFrameW) / 2) - partGap / 2 : 0;
        int topMargin = (AppFrame.FRAME_HEIGHT > imageDrawingFrameH) ? Math.round((AppFrame.FRAME_HEIGHT - imageDrawingFrameH) / 2) - partGap / 2 : 0;


        //Coordinates for 1 items like [X1,Y1] (destination)
        c1Des = new Coordinate[4];
        //Coordinates for 2 items like [X2,Y2] (destination)
        c2Des = new Coordinate[4];

        //Coordinates for 1 items like [X1,Y1] (resource)
        c1Res = new Coordinate[4];
        //Coordinates for 2 items like [X2,Y2] (resource)
        c2Res = new Coordinate[4];

        /*
         * In this situation there are 2 Y values for one X value
         * EX: for x = 0 --> y = 0 or y = 5;
         *      ----------------------------------
         *      | [0, 0]        | [5, 0]         |<----c1Des
         *      | (1)   [5, 5]  | (3)   [10, 5]  |<----c2Des
         *      |---------------|----------------|
         *      | [0, 5]        | [5, 5]         |<----c1Des
         *      | (2)   [5, 10] | (4)   [10, 10] |<----c2Des
         *      ----------------------------------
         * */
        for (int i = 0; i < 2; i++) {//for loop for find X

            desX1 = i * framePartW;
            if (desX1 > 0) desX1 += partGap;
            desX2 = desX1 + framePartW;


            resX1 = i * imgPartW;
            resX2 = resX1 + imgPartW;

            for (int j = 0; j < 2; j++) {//for loop for find Y

                desY1 = j * framePartH;
                if (desY1 > 0) desY1 += partGap;
                desY2 = desY1 + framePartH;

                resY1 = j * imgPartH;
                resY2 = resY1 + imgPartH;

                //Coordinates for X1,Y1
                c1Des[Math.abs(i * 2 + j)] = new Coordinate(desX1 + leftMargin, desY1 + topMargin);
                c1Res[Math.abs(i * 2 + j)] = new Coordinate(resX1, resY1);

                //Coordinate for X2,Y2
                c2Des[Math.abs(i * 2 + j)] = new Coordinate(desX2 + leftMargin, desY2 + topMargin);
                c2Res[Math.abs(i * 2 + j)] = new Coordinate(resX2, resY2);
            }


        }

    }

    public void animate() {
        new Thread(() -> {
            partGap = 200;
            while (partGap > 0) {
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
                imageConfig();
                repaint();
                revalidate();
                partGap--;
            }
        }).start();
    }

    public void changeImage(File f){
        try {
            bi = ImageIO.read(f);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "The selected file is not valid!", "Error",JOptionPane.ERROR_MESSAGE);
        }
        imageConfig();
        repaint();
        revalidate();
    }

}
