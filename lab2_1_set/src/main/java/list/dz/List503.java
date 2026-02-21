/*проверка на пустоту
проверка наличия элемента
добавление элемента в конец
добавление в позицию i ( 0 < i <= size)
удаление элемента (по индексу) -> удаленный элемент
очистка структуры
получение элемента по индексу
конвертация в массив
*/

package list.dz;

public interface List503<T> {
    int size();
    boolean isEmpty();
    //void add(T[] o);
    void addToPosition(T o);
    void remove(T o);

    Object[] add(Object o);

    void clear();
    void search();
    Object[] toArray();
}
