package interfacee;

public class SortableMain {
    public static void main(String[] args) {
        Sortable sortable = new SelectionSort();
        sortable.sort(44);

        Sortable sortable2 = new BubbleSort();
        sortable2.sort(76);
    }
}
