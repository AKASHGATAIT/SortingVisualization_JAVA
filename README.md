# Sorting Visualization

An interactive **Sorting Algorithm Visualization** application developed using **Java Swing**. This project helps users understand how different sorting algorithms work through visual animations.

Users can select different sorting algorithms, generate random arrays, adjust animation speed, and watch how elements are sorted step by step.

## Features

- Interactive graphical user interface using Java Swing.
- Supports 8 different sorting algorithms.
- Generate random arrays with adjustable array size.
- Control sorting animation speed.
- Visual representation of array elements using bars.
- Highlight elements during sorting.
- Reset the array to its original state.
- Display sorting status and operation statistics.
- Separate algorithm information page.

## Sorting Algorithms

This project supports the following algorithms:

| No. | Algorithm | Best Case | Average Case | Worst Case |
|---|---|---|---|---|
| 1 | Bubble Sort | O(n) | O(n²) | O(n²) |
| 2 | Selection Sort | O(n²) | O(n²) | O(n²) |
| 3 | Insertion Sort | O(n) | O(n²) | O(n²) |
| 4 | Quick Sort | O(n log n) | O(n log n) | O(n²) |
| 5 | Merge Sort | O(n log n) | O(n log n) | O(n log n) |
| 6 | Heap Sort | O(n log n) | O(n log n) | O(n log n) |
| 7 | Shell Sort | Depends on gap sequence | Depends on gap sequence | O(n²) with halving gaps |
| 8 | Counting Sort | O(n + k) | O(n + k) | O(n + k) |

## Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **IDE:** Visual Studio Code
- **JDK:** Java 21

## Project Structure

```text
SortingVisualization/
│
├── algorithms/
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── SortStepListener.java
│   ├── QuickSort.java
│   ├── MergeSort.java
│   ├── HeapSort.java
│   ├── ShellSort.java
│   └── CountingSort.java
│
├── Main.java
├── MainFrame.java
├── SortingPanel.java
├── SortingController.java
├── ArrayGenerator.java
├── AlgorithmInfoPanel.java
└── README.md
```

## How to Run the Project

### 1. Install Java

Install JDK 21 or a compatible newer JDK.

Check your Java installation:

```bash
java -version
javac -version
```

### 2. Clone the Repository

```bash
gh repo clone AKASHGATAIT/SortingVisualization_JAVA
```

### 3. Open the Project

Open the project folder in Visual Studio Code.

### 4. Compile the Project

If your Java source files are arranged with the package structure shown above and located directly in the project root:

```bash
run the main file
```

### 5. Run the Application

```bash
java -cp out SortingVisualization.Main
```

## How to Use

1. Open the Sorting Visualization application.
2. Select a sorting algorithm from the dropdown.
3. Choose the array size using the length slider.
4. Adjust the animation speed.
5. Click **Generate Array** to create random values.
6. Click **Sort** to visualize the selected algorithm.
7. Click **Reset** to restore the original array.

## Learning Objectives

- Understand how different sorting algorithms work.
- Learn algorithm time and space complexity.
- Understand comparison-based and non-comparison-based sorting.
- Improve knowledge of arrays and data structures.
- Visualize sorting operations through animations.
- Practice Java programming and Swing GUI development.

## Future Improvements

- Add more sorting algorithms.
- Improve comparison and swap statistics.
- Add sorting performance comparison.
- Display execution time for each algorithm.
- Improve the user interface and visualization design.

## Author
**Akash Gatait**

GitHub: https://github.com/AKASHGATAIT/SortingVisualization_JAVA

## License
This project is open-source and available under the MIT License.

<img width="1917" height="1037" alt="photo_1" src="https://github.com/user-attachments/assets/74881233-0304-4142-977d-3b2e94c8a96a" />
