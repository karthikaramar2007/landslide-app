import glob
import re

for filepath in glob.glob('app/api/routes/*.py'):
    with open(filepath, 'r', encoding='utf-8') as f:
        content = f.read()
        
    if 'Query(' in content:
        # We want to replace Query(default, min, max) -> Query(default, ge=min, le=max)
        # And Query(default, min) -> Query(default, ge=min)
        
        # Replace 3 args Query(100, 1, 2000)
        content = re.sub(r'Query\(\s*(\d+)\s*,\s*(\d+)\s*,\s*(\d+)\s*\)', r'Query(\1, ge=\2, le=\3)', content)
        # Replace 2 args Query(0, 0)
        content = re.sub(r'Query\(\s*(\d+)\s*,\s*(\d+)\s*\)', r'Query(\1, ge=\2)', content)
        
        with open(filepath, 'w', encoding='utf-8') as f:
            f.write(content)
        print(f"Fixed {filepath}")
