# Input/Requirements Area - Usage Guide

## Overview

The **Input/Requirements** text area is a multi-purpose field that allows you to:
1. **View CSV preview** after loading a file
2. **Paste CSV data directly** without using a file
3. **Enter requirements and notes** for your operations
4. **Edit data** before loading it into collections

---

## How to Use

### Method 1: View CSV Preview (Automatic)

When you load a CSV file using "Browse..." and "Load CSV":
- The CSV data automatically appears in the Input/Requirements area
- Shows first 10 records as a preview
- You can see what data was loaded
- You can edit this data if needed

**Example:**
```
CSV Preview (5 records):
----------------------------------------
Name,Age,City
John,25,New York
Alice,30,London
Bob,22,Paris
Charlie,35,Tokyo
Diana,28,Sydney

You can edit this data or paste new CSV data here.
```

---

### Method 2: Paste CSV Data Directly

Instead of using a file, you can paste CSV data directly:

1. **Click in the Input/Requirements area**
2. **Paste your CSV data** (Ctrl+V / Cmd+V)
3. **Click "Load from Input Area" button** (below the text area)
4. **Select your collection type**
5. **Data is loaded!**

**Example CSV data to paste:**
```
Name,Age,City
John,25,New York
Alice,30,London
Bob,22,Paris
```

**Or for Graph:**
```
A,B,5
A,C,3
B,C,2
B,D,6
```

**Or for Tree (one value per line):**
```
M
D
Q
B
F
```

---

### Method 3: Enter Requirements/Notes

You can use this area to write notes about your operations:

**Example:**
```
Requirements:
1. Load student data
2. Sort by age
3. Find students older than 25
4. Calculate average age
```

This is useful for:
- Documenting what you want to do
- Keeping track of your workflow
- Writing notes about the data

---

### Method 4: Edit Data Before Loading

1. Load a CSV file (data appears in Input area)
2. **Edit the data** in the Input/Requirements area
3. Click **"Load from Input Area"** to load the edited version

**Example - Adding a new row:**
```
Original:
Name,Age,City
John,25,New York

Edited (added new row):
Name,Age,City
John,25,New York
Sarah,27,Boston
```

---

## Step-by-Step Examples

### Example 1: Quick Test Without File

1. Click in **Input/Requirements** area
2. Type or paste:
   ```
   Item1
   Item2
   Item3
   ```
3. Click **"Load from Input Area"**
4. Select **"Stack"** or **"Queue"**
5. Click **"Execute"** with **"Display"** operation

---

### Example 2: Load Graph Data from Text

1. Paste this in Input/Requirements:
   ```
   A,B,5
   A,C,3
   B,C,2
   B,D,6
   C,D,7
   ```
2. Click **"Load from Input Area"**
3. Select **"Graph"** collection type
4. Select **"Display"** to see the graph structure
5. Try **"BFS"** with parameter `A`

---

### Example 3: Edit Loaded Data

1. Load `sample_array.csv` using Browse button
2. Data appears in Input/Requirements area
3. **Add a new line** at the end:
   ```
   Emma,32,Chicago
   ```
4. Click **"Load from Input Area"**
5. Now your collection has the new data!

---

## Tips

1. **Clear the area**: Use "Clear All" from File menu or manually delete text
2. **Copy from file**: Open a CSV file in a text editor, copy all, and paste here
3. **Quick edits**: Edit data directly in the input area before loading
4. **Multiple formats**: Supports all CSV formats (Array, Graph, Tree, etc.)
5. **No file needed**: You can work entirely from the input area without files

---

## CSV Format Examples

### For Arrays/LinkedLists/Stacks/Queues:
```
Column1,Column2,Column3
Value1,Value2,Value3
Value4,Value5,Value6
```

### For Graphs:
```
Source,Destination,Weight
A,B,5
B,C,3
C,D,2
```

### For Trees:
```
Value1
Value2
Value3
Value4
```
(One value per line, no commas)

---

## Common Use Cases

### Use Case 1: Quick Data Entry
- Type data directly instead of creating a file
- Useful for small datasets or testing

### Use Case 2: Data Modification
- Load file → Edit in input area → Reload
- Quick way to modify data without editing files

### Use Case 3: Copy-Paste Workflow
- Copy data from Excel/Google Sheets
- Paste directly into input area
- No need to save as CSV file first

### Use Case 4: Requirements Documentation
- Write what you want to accomplish
- Keep notes about operations
- Document your workflow

---

## Button: "Load from Input Area"

This button appears **below** the Input/Requirements text area.

**When to use:**
- After pasting CSV data
- After editing data in the input area
- When you want to load data from text instead of file

**What it does:**
- Parses the CSV data from the text area
- Loads it into the selected collection type
- Shows results in the Output area

---

## Notes

- The input area supports **multi-line text**
- You can use **Ctrl+A** (Cmd+A on Mac) to select all
- **Ctrl+C** / **Ctrl+V** for copy/paste
- Data is parsed the same way as CSV files
- Empty lines are ignored
- Supports quoted fields with commas

---

## Troubleshooting

**Problem**: "No valid CSV data found"
- **Solution**: Make sure your data has proper CSV format (comma-separated)

**Problem**: Data not loading
- **Solution**: Check that you've selected a collection type first

**Problem**: Want to clear and start over
- **Solution**: Use "Clear All" from File menu or manually delete text

