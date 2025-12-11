import re

def extract_names_with_3digit_area_code(file_path):
    try:
        # Open the file and read its content
        with open(file_path, 'r') as file:
            lines = file.readlines()

        # Regular expression to match names with 3-digit area code phone numbers
        pattern = r'([A-Za-z]+)\s+\d{3}-\d{8}'

        # Extract matching names
        matches = []
        for line in lines:
            matches.extend(re.findall(pattern, line))

        # Display the results
        if matches:
            print("Names with 3-digit area code phone numbers:")
            for name in matches:
                print(name)
        else:
            print("No names with 3-digit area code phone numbers were found.")

    except FileNotFoundError:
        print(f"Error: File not found at {file_path}")
    except Exception as e:
        print(f"An error occurred: {e}")

# Example usage
# Replace 'input.txt' with the actual path to your input file
file_path = 'input.txt'
extract_names_with_3digit_area_code(file_path)
