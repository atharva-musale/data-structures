package org.keeda.core.list;

import org.keeda.core.node.INode;

public interface IList {
  /**
   * Getter for head node
   *
   * @return head node
   */
  public INode getHead();

  /**
   * Setter for head node
   *
   * @param head head node
   */
  public void setHead(INode head);

  /**
   * Displays the list
   */
  public void displayList();

  /**
   * Adds a new node
   *
   * @param value value for new node
   */
  public void addNewNode(String value);

  /**
   * Removes the last node
   */
  public void removeLastNode();

  /**
   * Removes the first node which has given value
   *
   * @param value value to be removed
   */
  public void removeFirstNodeWithValue(String value);

  /**
   * Removes all occurrences of the value from the list
   *
   * @param value value to be removed
   */
  public void removeAllNodesWithValue(String value);
}
