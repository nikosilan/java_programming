package controller;

import model.Pet;

public class PetController {
    private static final double SPEED = 160;

    private final Pet pet;
    private final double width;
    private final double height;

    private boolean hasTarget = false;
    private double targetX;
    private double targetY;

    public PetController(double width, double height) {
        this.width = width;
        this.height = height;
        this.pet = new Pet(width / 2, height / 2);
    }

    public void setTarget(double x, double y) {
        targetX = Math.max(0, Math.min(width, x));
        targetY = Math.max(0, Math.min(height, y));
        hasTarget = true;
    }

    public void clearTarget() {
        hasTarget = false;
    }

    public boolean isMoving() {
        return hasTarget;
    }

    public void update(double elapsedSeconds) {
        if (!hasTarget) {
            return;
        }
        double dx = targetX - pet.getX();
        double dy = targetY - pet.getY();
        double distance = Math.hypot(dx, dy);
        double step = SPEED * elapsedSeconds;

        if (distance <= step) {
            pet.setLocation(targetX, targetY);
            hasTarget = false;
        } else {
            double angle = Math.atan2(dy, dx);
            pet.setLocation(pet.getX() + Math.cos(angle) * step,
                            pet.getY() + Math.sin(angle) * step);
        }
    }

    public double getPetX() {
        return pet.getX();
    }

    public double getPetY() {
        return pet.getY();
    }
}
