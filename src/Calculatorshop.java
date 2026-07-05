import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class Calculatorshop extends JFrame {
    
    public Calculatorshop() {
        setTitle("Магазин");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        AnimationPanel panel = new AnimationPanel();
        add(panel);
        
        setVisible(true);
    }
    
    class AnimationPanel extends JPanel {
        
        private JTextField txtPrice, txtDiscount, txtResult;
        private JButton btnCalc;
        private ArrayList<Star> stars = new ArrayList<>();
        private ArrayList<Firework> fireworks = new ArrayList<>();
        private ArrayList<Particle> particles = new ArrayList<>();
        private Random rand = new Random();
        
        private int logoY = -100;
        private int targetLogoY = 15;
        private boolean logoMoving = true;
        private int speed = 1;
        private JLabel logo;
        
        public AnimationPanel() {
            setLayout(null);
            setBackground(new Color(10, 10, 40));
            
            try {
                ImageIcon logoImage = new ImageIcon("images/magnit.png");
                Image img = logoImage.getImage().getScaledInstance(350, 100, Image.SCALE_SMOOTH);
                logo = new JLabel(new ImageIcon(img));
                logo.setBounds(180, logoY, 350, 100);
                add(logo);
            } catch (Exception e) {
                logo = new JLabel("МАГАЗИН");
                logo.setFont(new Font("Arial", Font.BOLD, 24));
                logo.setForeground(Color.WHITE);
                logo.setBounds(180, logoY, 350, 40);
                add(logo);
            }
            
            JLabel lblPrice = new JLabel("ЦЕНА:");
            lblPrice.setFont(new Font("Arial", Font.BOLD, 24));
            lblPrice.setForeground(Color.WHITE);
            lblPrice.setBounds(40, 160, 150, 50);
            add(lblPrice);
            
            txtPrice = new JTextField();
            txtPrice.setBounds(180, 160, 350, 50);
            txtPrice.setFont(new Font("Arial", Font.PLAIN, 20));
            add(txtPrice);
            
            JLabel lblDiscount = new JLabel("СКИДКА:");
            lblDiscount.setFont(new Font("Arial", Font.BOLD, 24));
            lblDiscount.setForeground(Color.WHITE);
            lblDiscount.setBounds(40, 225, 150, 50);
            add(lblDiscount);
            
            txtDiscount = new JTextField();
            txtDiscount.setBounds(180, 225, 350, 50);
            txtDiscount.setFont(new Font("Arial", Font.PLAIN, 20));
            add(txtDiscount);
            
            btnCalc = new JButton("РАССЧИТАТЬ");
            btnCalc.setBounds(200, 295, 320, 70);
            btnCalc.setBackground(new Color(0, 150, 0));
            btnCalc.setForeground(Color.WHITE);
            btnCalc.setFont(new Font("Arial", Font.BOLD, 24));
            btnCalc.setFocusPainted(false);
            add(btnCalc);
            
            JLabel lblResult = new JLabel("ИТОГО:");
            lblResult.setFont(new Font("Arial", Font.BOLD, 24));
            lblResult.setForeground(Color.WHITE);
            lblResult.setBounds(40, 420, 150, 50);
            add(lblResult);
            
            txtResult = new JTextField();
            txtResult.setBounds(180, 420, 350, 50);
            txtResult.setEditable(false);
            txtResult.setFont(new Font("Arial", Font.BOLD, 20));
            add(txtResult);

            for (int i = 0; i < 40; i++) {
                stars.add(new Star(
                    rand.nextInt(800),
                    rand.nextInt(620),
                    rand.nextInt(4) + 2,
                    rand.nextDouble() * 2 - 1,
                    rand.nextDouble() * 2 - 1
                ));
            }
            

            btnCalc.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    calculate();
                    startFireworks();
                }
            });
            
            Timer timer = new Timer(30, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (logoMoving) {
                        if (logoY > -30) {
                            speed = 4;
                        } else if (logoY > -50) {
                            speed = 2;
                        } else {
                            speed = 1;
                        }
                        
                        logoY += speed;
                        
                        if (logoY >= targetLogoY) {
                            logoY = targetLogoY;
                            logoMoving = false;
                        }
                        logo.setBounds(180, logoY, 350, 100);
                    }
                    
                    moveStars();
                    moveFireworks();
                    moveParticles();
                    repaint();
                }
            });
            timer.start();
        }
        

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            

            g2d.setColor(new Color(255, 215, 0));
            for (Star s : stars) {
                g2d.fillOval(s.x, s.y, s.size, s.size);
            }
            

            for (Firework f : fireworks) {
                int fx = (int)Math.round(f.x);
                int fy = (int)Math.round(f.y);
                
                g2d.setColor(new Color(f.r, f.g, f.b, 80));
                g2d.fillOval(fx - 40, fy - 40, 80, 80);
                
                g2d.setColor(new Color(f.r, f.g, f.b, 200));
                int halfSize = f.size / 2;
                g2d.fillOval(fx - halfSize, fy - halfSize, f.size, f.size);
                
                g2d.setColor(new Color(255, 255, 255, 120));
                g2d.fillOval(fx - f.size/5, fy - f.size/5, f.size/3, f.size/3);
            }
            
            for (Particle p : particles) {
                g2d.setColor(new Color(p.r, p.g, p.b, p.alpha));
                g2d.fillOval((int)p.x, (int)p.y, p.size, p.size);
            }
        }
        
        private void moveStars() {
            for (Star s : stars) {
                s.x += s.speedX;
                s.y += s.speedY;
                if (s.x < 0 || s.x > 780) s.speedX = -s.speedX;
                if (s.y < 0 || s.y > 600) s.speedY = -s.speedY;
            }
        }
        
        private void moveFireworks() {
            for (int i = fireworks.size() - 1; i >= 0; i--) {
                Firework f = fireworks.get(i);
                
                f.y -= f.speedY;
                f.x += f.speedX;
                f.speedY -= 0.08;
                
                if (f.size < 40) {
                    f.size += 0.5;
                }
                
                f.life--;
                
                if (f.life <= 0) {
                    explodeFirework(f);
                    fireworks.remove(i);
                }
            }
        }
        
        private void explodeFirework(Firework f) {
            for (int i = 0; i < 120; i++) {
                double angle = rand.nextDouble() * 2 * Math.PI;
                double speed = 2 + rand.nextDouble() * 7;
                int size = 3 + rand.nextInt(5);
                
                int r = f.r + rand.nextInt(60) - 30;
                int g = f.g + rand.nextInt(60) - 30;
                int b = f.b + rand.nextInt(60) - 30;
                
                r = Math.max(0, Math.min(255, r));
                g = Math.max(0, Math.min(255, g));
                b = Math.max(0, Math.min(255, b));
                
                particles.add(new Particle(
                    f.x, f.y,
                    Math.cos(angle) * speed,
                    Math.sin(angle) * speed - 2,
                    size,
                    255,
                    r, g, b
                ));
            }
            
            for (int i = 0; i < 50; i++) {
                double angle = rand.nextDouble() * 2 * Math.PI;
                double speed = 4 + rand.nextDouble() * 8;
                int size = 2 + rand.nextInt(4);
                
                particles.add(new Particle(
                    f.x + (rand.nextDouble() - 0.5) * 10,
                    f.y + (rand.nextDouble() - 0.5) * 10,
                    Math.cos(angle) * speed,
                    Math.sin(angle) * speed - 2,
                    size,
                    200,
                    f.r, f.g, f.b
                ));
            }
            
            for (int i = 0; i < 30; i++) {
                double angle = rand.nextDouble() * 2 * Math.PI;
                double speed = 2 + rand.nextDouble() * 5;
                particles.add(new Particle(
                    f.x + (rand.nextDouble() - 0.5) * 5,
                    f.y + (rand.nextDouble() - 0.5) * 5,
                    Math.cos(angle) * speed,
                    Math.sin(angle) * speed - 1,
                    1,
                    255,
                    255, 255, 220
                ));
            }
        }
        
        private void moveParticles() {
            for (int i = particles.size() - 1; i >= 0; i--) {
                Particle p = particles.get(i);
                p.x += p.vx;
                p.y += p.vy;
                p.vy += 0.05;
                p.alpha -= 5;
                p.size *= 0.97;
                
                if (p.alpha < 0 || p.size < 0.5) {
                    particles.remove(i);
                }
            }
        }
        
        private void startFireworks() {
            for (int explosion = 0; explosion < 8; explosion++) {
                int cx = 60 + rand.nextInt(680);
                int cy = 250 + rand.nextInt(180);
                Color[] colors = {
                    Color.RED, Color.ORANGE, Color.YELLOW, 
                    Color.GREEN, Color.CYAN, Color.MAGENTA, 
                    Color.PINK, new Color(255, 100, 200),
                    new Color(100, 255, 100), new Color(255, 200, 50)
                };
                Color c = colors[rand.nextInt(colors.length)];
                
                Firework f = new Firework(
                    cx, cy,
                    c.getRed(), c.getGreen(), c.getBlue(),
                    25,
                    6 + rand.nextDouble() * 5,
                    (rand.nextDouble() - 0.5) * 3,
                    25
                );
                fireworks.add(f);
            }
        }
        
        private void calculate() {
            try {
                double price = Double.parseDouble(txtPrice.getText());
                double discount = Double.parseDouble(txtDiscount.getText());
                
                if (discount < 0 || discount > 100) {
                    JOptionPane.showMessageDialog(this, "Скидка от 0 до 100%!");
                    return;
                }
                
                double result = price * (1 - discount / 100);
                txtResult.setText(String.format("%.2f руб", result));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Введите числа!");
            }
        }
        
        class Star {
            int x, y, size;
            double speedX, speedY;
            Star(int x, int y, int size, double speedX, double speedY) {
                this.x = x; this.y = y; this.size = size;
                this.speedX = speedX * 1.5;
                this.speedY = speedY * 1.5;
            }
        }
        
        class Firework {
            double x, y, speedX, speedY;
            int size, r, g, b, life;
            Firework(double x, double y, int r, int g, int b, int size, double speedY, double speedX, int life) {
                this.x = x; this.y = y;
                this.r = r; this.g = g; this.b = b;
                this.size = size;
                this.speedY = speedY;
                this.speedX = speedX;
                this.life = life;
            }
        }
        
        class Particle {
            double x, y, vx, vy;
            int size, alpha, r, g, b;
            Particle(double x, double y, double vx, double vy, int size, int alpha, int r, int g, int b) {
                this.x = x; this.y = y;
                this.vx = vx; this.vy = vy;
                this.size = size; this.alpha = alpha;
                this.r = r; this.g = g; this.b = b;
            }
        }
    }
    
    public static void main(String[] args) {
        new Calculatorshop();
    }
}