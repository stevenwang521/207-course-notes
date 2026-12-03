/**
 * Represents a rectangle defined by its width and height.
 */
public final class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param initialWidth  the width of the rectangle
   * @param initialHeight the height of the rectangle
   */
  public Rectangle(final double initialWidth, final double initialHeight) {
    this.width = initialWidth;
    this.height = initialHeight;
  }

  /**
   * Computes the area of the rectangle.
   *
   * @return the area, equal to width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle's width and height by the given factor.
   *
   * @param factor the multiplier applied to both dimensions
   */
  public void scale(final double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle's area is strictly greater
   */
  public boolean isLargerThan(final Rectangle other) {
    return area() > other.area();
  }
}