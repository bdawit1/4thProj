package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

import systemImp.*;

@FixMethodOrder(MethodSorters.NAME_ASCENDING) 
public class StudentTests {
	
	@Test
    public void testBidirectionalBubbleSort() {
        Student[] students = {
            new Student("Alice", 3, 3.8),
            new Student("Bob", 1, 3.5),
            new Student("Charlie", 5, 3.2),
            new Student("David", 4, 3.9),
            new Student("Eve", 2, 3.7)
        };
        
        String result = SearchAndSortUtil.bidirectionalBubbleSort(students);
        
        Student[] expected = {
            new Student("Bob", 1, 3.5),
            new Student("Eve", 2, 3.7),
            new Student("Alice", 3, 3.8),
            new Student("David", 4, 3.9),
            new Student("Charlie", 5, 3.2)
        };
        
        assertArrayEquals("Students should be sorted by ID", expected, students);
    }

    @Test
    public void testRecursiveBidirectionalSelectionSort() {
        Student[] students = {
            new Student("Alice", 3, 3.8),
            new Student("Bob", 1, 3.5),
            new Student("Charlie", 5, 3.2),
            new Student("David", 4, 3.9),
            new Student("Eve", 2, 3.7)
        };
        
        StringBuilder log = new StringBuilder();
        SearchAndSortUtil.recursiveBidirectionalSelectionSort(students, 0, students.length - 1, log);
        
        Student[] expected = {
            new Student("Bob", 1, 3.5),
            new Student("Eve", 2, 3.7),
            new Student("Alice", 3, 3.8),
            new Student("David", 4, 3.9),
            new Student("Charlie", 5, 3.2)
        };
        
        assertArrayEquals("Students should be sorted by ID", expected, students);
    }
    @Test
    public void testMergePriorityLists() {
        PriorityList<Person> list1 = new PriorityList<>(5, false, null);
        PriorityList<Person> list2 = new PriorityList<>(5, false, null);

        list1.add(new Person("Alice", 2));
        list1.add(new Person("Bob", 4));
        list1.add(new Person("Charlie", 6));

        list2.add(new Person("David", 1));
        list2.add(new Person("Eve", 3));
        list2.add(new Person("Frank", 5));

        PriorityList<Person> mergedList = PriorityListUtils.mergePriorityLists(list1, list2);
        
        Person[] expected = {
            new Person("David", 1),
            new Person("Alice", 2),
            new Person("Eve", 3),
            new Person("Bob", 4),
            new Person("Frank", 5),
            new Person("Charlie", 6)
        };
        
        for (int i = 0; i < expected.length; i++) {
            assertEquals("Merged list should have correct order", expected[i].toString(), mergedList.get(i).toString());
        }
    }
}