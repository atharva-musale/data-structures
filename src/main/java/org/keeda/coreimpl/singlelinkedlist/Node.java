package org.keeda.coreimpl.singlelinkedlist;

import org.keeda.core.node.INode;

public class Node implements INode {
  private String value;
  private INode next;

  public Node(String value, INode next) {
    this.value = value;
    this.next = next;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getValue() {
    return value;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setValue(String value) {
    this.value = value;
  }

  /**
   * Getter for next node
   *
   * @return next node
   */
  @Override
  public INode getNext() {
    return next;
  }

  /**
   * Sets the value for next node
   *
   * @param next next node
   */
  @Override
  public void setNext(INode next) {
    this.next = next;
  }
}
