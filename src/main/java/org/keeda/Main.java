package org.keeda;
import org.keeda.core.dsrunner.IDataStructureRunner;
import org.keeda.coreimpl.singlelinkedlist.RunnableSingleLinkedList;

public class Main {
  public static void main(String[] args) {
    IDataStructureRunner runnableSingleLinkedList = new RunnableSingleLinkedList();
    runnableSingleLinkedList.run();
  }
}
