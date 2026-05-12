import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Iterator;

public class Main extends Application {

    // Movement keys
    private boolean up, down, left, right;

    // Game stats
    private int score = 0;
    private int health = 100;

    @Override
    public void start(Stage stage) {

        // Canvas
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Space background
        Image background =
                new Image(getClass().getResourceAsStream("/assets/space.png"));

        // Engine
        GameEngine engine = new GameEngine();

        // Player
        Player player = new Player(370, 500);
        engine.addObject(player);

        // Lists
        ArrayList<Enemy> enemies = new ArrayList<>();
        ArrayList<Coin> coins = new ArrayList<>();
        ArrayList<Bullet> bullets = new ArrayList<>();
        ArrayList<Explosion> explosions = new ArrayList<>();

        // Create enemies
        for (int i = 0; i < 5; i++) {

            Enemy enemy = new Enemy(
                    Math.random() * 740,
                    Math.random() * 300
            );

            enemies.add(enemy);
            engine.addObject(enemy);
        }

        // Create coins
        for (int i = 0; i < 5; i++) {

            Coin coin = new Coin(
                    Math.random() * 740,
                    Math.random() * 500
            );

            coins.add(coin);
            engine.addObject(coin);
        }

        // Scene
        Scene scene = new Scene(new StackPane(canvas));

        // Key Press
        scene.setOnKeyPressed(e -> {

            if (e.getCode() == KeyCode.W) up = true;
            if (e.getCode() == KeyCode.S) down = true;
            if (e.getCode() == KeyCode.A) left = true;
            if (e.getCode() == KeyCode.D) right = true;

            // Shoot bullet
            if (e.getCode() == KeyCode.SPACE) {

                Bullet bullet = new Bullet(
                        player.getX() + 20,
                        player.getY()
                );

                bullets.add(bullet);
                engine.addObject(bullet);
            }
        });

        // Key Release
        scene.setOnKeyReleased(e -> {

            if (e.getCode() == KeyCode.W) up = false;
            if (e.getCode() == KeyCode.S) down = false;
            if (e.getCode() == KeyCode.A) left = false;
            if (e.getCode() == KeyCode.D) right = false;
        });

        // Game Loop
        new AnimationTimer() {

            @Override
            public void handle(long now) {

                // Draw background
                gc.drawImage(background, 0, 0, 800, 600);

                // Move player
                player.move(up, down, left, right);

                // Draw objects
                for (GameObject obj : engine.getObjects()) {

                    obj.update();
                    obj.draw(gc);
                }

                // Coin collision
                for (Coin coin : coins) {

                    if (Collision.checkCollision(player, coin)) {

                        score += 10;

                        coin.setX(Math.random() * 740);
                        coin.setY(Math.random() * 500);
                    }
                }

                // Enemy collision
                for (Enemy enemy : enemies) {

                    if (Collision.checkCollision(player, enemy)) {

                        health -= 1;
                    }
                }

                // Bullet collision
                Iterator<Bullet> bulletIterator = bullets.iterator();

                while (bulletIterator.hasNext()) {

                    Bullet bullet = bulletIterator.next();

                    Iterator<Enemy> enemyIterator = enemies.iterator();

                    while (enemyIterator.hasNext()) {

                        Enemy enemy = enemyIterator.next();

                        if (Collision.checkCollision(bullet, enemy)) {

                            // Explosion
                            Explosion explosion =
                                    new Explosion(enemy.getX(), enemy.getY());

                            explosions.add(explosion);
                            engine.addObject(explosion);

                            // Remove enemy
                            enemyIterator.remove();
                            engine.getObjects().remove(enemy);

                            // Remove bullet
                            bulletIterator.remove();
                            engine.getObjects().remove(bullet);

                            // Increase score
                            score += 50;

                            // Spawn new enemy
                            Enemy newEnemy = new Enemy(
                                    Math.random() * 740,
                                    -60
                            );

                            enemies.add(newEnemy);
                            engine.addObject(newEnemy);

                            break;
                        }
                    }
                }

                // Remove finished explosions
                Iterator<Explosion> explosionIterator =
                        explosions.iterator();

                while (explosionIterator.hasNext()) {

                    Explosion explosion = explosionIterator.next();

                    if (explosion.isFinished()) {

                        explosionIterator.remove();
                        engine.getObjects().remove(explosion);
                    }
                }

                // Remove bullets off screen
                Iterator<Bullet> removeBullet = bullets.iterator();

                while (removeBullet.hasNext()) {

                    Bullet bullet = removeBullet.next();

                    if (bullet.isOffScreen()) {

                        removeBullet.remove();
                        engine.getObjects().remove(bullet);
                    }
                }

                // HUD
                gc.setFont(Font.font("Consolas", 24));

                gc.setFill(Color.WHITE);
                gc.fillText("SCORE : " + score, 20, 35);

                gc.setFill(Color.LIME);
                gc.fillText("HEALTH : " + health, 20, 70);

                // Game Over
                if (health <= 0) {

                    gc.setFill(Color.RED);
                    gc.setFont(Font.font("Consolas", 50));

                    gc.fillText("GAME OVER", 220, 300);

                    gc.setFill(Color.WHITE);
                    gc.setFont(Font.font("Consolas", 25));

                    gc.fillText("FINAL SCORE : " + score,
                            280, 350);

                    stop();
                }
            }

        }.start();

        // Window
        stage.setTitle("Pixel Space Shooter");

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {

        launch();
    }
}