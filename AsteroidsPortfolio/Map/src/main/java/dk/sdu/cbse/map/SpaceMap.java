package dk.sdu.cbse.map;

import dk.sdu.cbse.common.services.MapService;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;
import javax.imageio.ImageIO;

public class SpaceMap implements MapService {
    @Override
    public String getMap() {
        try {
            BufferedImage img = new BufferedImage(800, 800, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g.setColor(new Color(5, 5, 20));
            g.fillRect(0, 0, 800, 800);


            Random rng = new Random(42);
            for (int i = 0; i < 300; i++) {
                int brightness = 140 + rng.nextInt(116);
                g.setColor(new Color(brightness, brightness, brightness));
                int x = rng.nextInt(800);
                int y = rng.nextInt(800);
                int size = rng.nextInt(2) + 1;
                g.fillOval(x, y, size, size);
            }

            g.dispose();

            File tmp = File.createTempFile("space", ".png");
            tmp.deleteOnExit();
            ImageIO.write(img, "PNG", tmp);
            
            return tmp.toURI().toString();
        } catch (Exception e) {
            return null;
        }
    }
}
