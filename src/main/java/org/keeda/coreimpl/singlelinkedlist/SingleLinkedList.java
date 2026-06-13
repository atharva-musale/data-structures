package org.keeda.coreimpl.singlelinkedlist;

import org.keeda.core.list.IList;
import org.keeda.core.node.INode;

public class SingleLinkedList implements IList {
  private INode head;

  /**
   * {@inheritDoc}
   */
  @Override
  public INode getHead() {
    return this.head;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setHead(INode head) {
    this.head = head;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayList() {
    if (head == null) {
      System.out.println("Empty List");
      return;
    }
    StringBuilder result = new StringBuilder();
    INode current = head;
    while (current != null) {
      result.append(current.getValue()).append(" -> ");
      current = current.getNext();
    }
    result.append("NULL");
    System.out.println(result);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addNewNode(String value) {
    if (head == null) {
      this.head = createNewNode(value);
    } else {
      INode current = head;
      while (current.getNext() != null) {
        current = current.getNext();
      }
      current.setNext(createNewNode(value));
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeLastNode() {
    if (head == null || head.getNext() == null) {
      System.out.println("Empty List");
      return;
    }
    INode current = head;
    while (current.getNext().getNext() != null) {
      current = current.getNext();
    }
    current.setNext(null);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeFirstNodeWithValue(String value) {
    if (head == null) {
      System.out.println("Empty List");
      return;
    }

    if (head.getValue().equals(value)) {
      head = head.getNext();
      return;
    }

    INode current = head;
    while (current.getNext() != null) {
      if (current.getNext().getValue().equals(value)) {
        current.setNext(current.getNext().getNext());
        return;
      }
      current = current.getNext();
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeAllNodesWithValue(String value) {
    while (head != null && head.getValue().equals(value)) {
      head = head.getNext();
    }

    INode current = head;
    while (current != null && current.getNext() != null) {
      if (current.getNext().getValue().equals(value)) {
        current.setNext(current.getNext().getNext());
      } else {
        current = current.getNext();
      }
    }
  }

  /**
   * Creates a new node from user value
   *
   * @param value value
   * @return new node
   */
  private INode createNewNode(String value) {
    return new Node(value, null);
  }
}
