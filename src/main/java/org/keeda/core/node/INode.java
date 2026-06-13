package org.keeda.core.node;

public interface INode {
  /**
   * Gets the value
   *
   * @return value
   */
  public String getValue();

  /**
   * Sets the value
   *
   * @param value value to be stores in the node
   */
  public void setValue(String value);

  /**
   * Gets the next node
   *
   * @return next node
   */
  public INode getNext();

  /**
   * Sets the next node
   *
   * @param next next node
   */
  public void setNext(INode next);
}
