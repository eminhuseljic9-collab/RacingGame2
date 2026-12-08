package com.racinggame2;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class RacingGame extends ApplicationAdapter {

    private OrthographicCamera camera;
    private ShapeRenderer shapes;
    private SpriteBatch batch;

    @Override
    public void create() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);

        shapes = new ShapeRenderer();
        batch = new SpriteBatch();
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.12f, 0.45f, 0.12f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        shapes.setProjectionMatrix(camera.combined);

        shapes.begin(ShapeRenderer.ShapeType.Filled);

        // Cesta
        shapes.setColor(0.18f, 0.18f, 0.18f, 1);
        shapes.rect(230, 0, 340, 480);

        // Bijele linije ceste
        shapes.setColor(1, 1, 1, 1);
        shapes.rect(245, 0, 8, 480);
        shapes.rect(547, 0, 8, 480);

        // Središnja isprekidana linija
        for (int y = 0; y < 480; y += 80) {
            shapes.rect(397, y, 6, 40);
        }

        // Automobil
        shapes.setColor(0.1f, 0.35f, 1f, 1);
        shapes.rect(345, 65, 110, 190);

        // Vjetrobransko staklo
        shapes.setColor(0.4f, 0.8f, 1f, 1);
        shapes.rect(360, 185, 80, 45);

        shapes.end();
    }

    @Override
    public void dispose() {
        shapes.dispose();
        batch.dispose();
    }
}
