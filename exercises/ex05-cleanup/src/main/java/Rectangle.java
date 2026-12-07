/**
 * Represents a rectangle defined by its width and height. This class provides the methods to
 * calculate the rectangle's area, to scale the rectangle, and to compare the area.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a new Rectangle with the specified width and height.
   *
   * @param w the width of the rectangle, must be non-negative
   * @param h the height of the rectangle, must be non-negative
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of the rectangle.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by the given factor.
   *
   * @param factor the factor by which the dimensions of the rectangle scale, must be non-negative
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether the area of the current rectangle is larger than that of the given rectangle.
   *
   * @param other the given rectangle to which we compare the area
   * @return whether the area of the current rectangle is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
