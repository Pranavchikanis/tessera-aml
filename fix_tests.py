import os

frontend_dir = r'c:\Users\Pranav\Major Project\Tessera\frontend\src\app'
for root, dirs, files in os.walk(frontend_dir):
    for file in files:
        if file.endswith('.spec.ts'):
            path = os.path.join(root, file)
            with open(path, 'r', encoding='utf-8') as f:
                content = f.read()
            
            if 'HttpClientTestingModule' not in content:
                imports = "import { HttpClientTestingModule } from '@angular/common/http/testing';\nimport { RouterTestingModule } from '@angular/router/testing';\n"
                content = imports + content
                
                import_idx = content.find('imports: [')
                if import_idx != -1:
                    end_idx = content.find(']', import_idx)
                    inside = content[import_idx+10:end_idx]
                    content = content[:import_idx+10] + inside + ", HttpClientTestingModule, RouterTestingModule" + content[end_idx:]
                    
                    with open(path, 'w', encoding='utf-8') as f:
                        f.write(content)
                        print(f'Fixed {path}')
