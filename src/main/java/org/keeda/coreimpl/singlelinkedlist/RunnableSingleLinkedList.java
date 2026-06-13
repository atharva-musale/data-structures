package org.keeda.coreimpl.singlelinkedlist;

import java.util.Scanner;

import org.keeda.core.dsrunner.IDataStructureRunner;
import org.keeda.core.list.IList;

public class RunnableSingleLinkedList implements IDataStructureRunner {
  @Override
  public void run() {
    Scanner sc = new Scanner(System.in);
    IList list = new SingleLinkedList();
    System.out.println("Running SingleLinkedList");
    System.out.println("------------------------");
    boolean exit = false;

    while (!exit) {
      System.out.println("Enter one of the following numbers to do the task:");
      System.out.println("1. Display the linked list.");
      System.out.println("2. Add a new node.");
      System.out.println("3. Remove first node with value.");
      System.out.println("4. Remove last node.");
      System.out.println("5. Remove all nodes with value.");
      System.out.println("0. Exit");
      System.out.println("Your choice: ");
      String choice = sc.nextLine();

      switch (choice) {
        case "0": {
          exit = true;
          break;
        }
        case "1": {
          list.displayList();
          break;
        }
        case "2": {
          System.out.println("Enter node value: ");
          String value = sc.nextLine();
          list.addNewNode(value);
          list.displayList();
          break;
        }
        case "3": {
          System.out.println("Enter value to remove: ");
          String value = sc.nextLine();
          list.removeFirstNodeWithValue(value);
          list.displayList();
          break;
        }
        case "4": {
          list.removeLastNode();
          list.displayList();
          break;
        }
        case "5": {
          System.out.println("Enter value to remove: ");
          String value = sc.nextLine();
          list.removeAllNodesWithValue(value);
          list.displayList();
          break;
        }
        default: {
          System.out.println("Invalid choice");
        }
      }
    }
    sc.close();
  }
}
