import os
from firecrawl import Firecrawl
import re
def read_api_key(file_path ="../txt/firecrawl_api_key.txt"):
    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            api_key = f.read().strip()  
        if not api_key:
            raise ValueError("API_KEY IS EMPTY")
        return api_key
    
    except FileNotFoundError:
        raise FileNotFoundError(f"API_KEY FILE CAN NOT FOUND: {file_path}")
    except Exception as e:
        raise Exception(f"API_EKY LOADING WRONG: {e}")
    
def read_url(file_path="crawl_url_list.txt"):
    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            url = [line.strip() for line in f.readlines() if line.strip()]
        if not url:
            raise ValueError("URL LIST IS EMPTY")
        print(url)
        return url
    
    except FileNotFoundError:
        raise FileNotFoundError(f"URL FILE CAN NOT FOUND: {file_path}")
    except Exception as e:
        raise Exception(f"URL LOADING WRONG: {e}")
    
def read_output_names(file_path="output_name.txt"):
    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            names = [line.strip() for line in f.readlines() if line.strip()]
        if not names:
            raise ValueError("OUTPUT NAME LIST IS EMPTY")
        print(names)
        return names
    
    except FileNotFoundError:
        raise FileNotFoundError(f"OUTPUT NAME FILE CAN NOT FOUND: {file_path}")
    except Exception as e:
        raise Exception(f"OUTPUT NAME LOADING WRONG: {e}")    

def scrape_single_webpage(path,name):
    try:
        api_key = read_api_key()
    except Exception as e:
        print(f"Can not load api_key: {e}")
        return
    try:
        urls = read_url(path)
        output_names = read_output_names(name)
    except Exception as e:
        print(f"Can not load url: {e}")
        return
    
    
    firecrawl = Firecrawl(api_key=api_key)
    urls = urls
    
    success_count = 0
    for i, (url, output_name) in enumerate(zip(urls, output_names)):
        try:
            print(f"\n[{i+1}/{len(output_names)}] Start crawling: {url}")
            print(f"Output file: {output_name}")
    
            #print(f"start crawling with scraping web:{url}")
            scrape_result = firecrawl.scrape(
                url,
                formats=['markdown'],
                exclude_tags=[
                    'nav',        # 导航栏
                    'aside',      # 侧边栏  
                    'footer',     # 页脚
                    'header',     # 页头
                    'script',     # 脚本
                    'style',      # 样式
                    'noscript'    # 无脚本内容
                    ],  
                only_main_content=True,  # 只抓取主要内容
                block_ads = True,
                remove_base64_images=True  # 移除base64图片减少噪音
                
            )
            
            if scrape_result:
                print("-----scraping success------")
                md_context = scrape_result.markdown
                    
                subdirectory = f"output/{output_name.replace('.md', '')}"
                os.makedirs(subdirectory, exist_ok=True)
                    
                save_file_name = f"{subdirectory}/{output_name}.md"
                
                with open(save_file_name, 'w', encoding='utf-8') as f:
                    f.write(md_context)
                print(f"Saved to: {save_file_name}")
                success_count += 1
                
            else:
                print('crawl failure: No result returned')
            
        except Exception as e:
            print(f'-----ERROR-----: {e}')
                
def scrape_all_suburl():
    try:
        api_key = read_api_key()
    except Exception as e:
        print(f"Can not load api_key: {e}")
        return
    
    try:
        urls = read_url()
        #output_names = read_output_names()
    except Exception as e:
        print(f"Can not load url: {e}")
        return
    
    # if len(urls) != len(output_names):
    #     print(f"Error: URL count ({len(urls)}) does not match output name count ({len(output_names)})")
    #     return
    
    firecrawl = Firecrawl(api_key=api_key)
    urls = urls
    
    success_count = 0
    for i, (url, output_name) in enumerate(zip(urls, output_names)):
        try:
            print(f"\n[{i+1}/{len(url)}] Start crawling: {url}")
            print(f"Output file: {output_name}")
    
            #print(f"start crawling with scraping web:{url}")
            scrape_result = firecrawl.scrape(
                url,
                formats=['markdown'],
                exclude_tags=[
                    'nav',        # 导航栏
                    'aside',      # 侧边栏  
                    'footer',     # 页脚
                    'header',     # 页头
                    'script',     # 脚本
                    'style',      # 样式
                    'noscript'    # 无脚本内容
                    ],  
                only_main_content=True,  # 只抓取主要内容
                # include_tags=['div', 'p', 'table', 'h1', 'h2', 'h3'],  # 可选：只包含这些标签
                # wait_for=2000,  # 等待2秒确保页面加载
                # timeout=30000,  # 30秒超时
                block_ads = True,
                remove_base64_images=True  # 移除base64图片减少噪音
                
            )
            
            if scrape_result:
                print("-----scraping success------")
                md_context = scrape_result.markdown
                    
                subdirectory = f"output/{output_name.replace('.md', '')}"
                os.makedirs(subdirectory, exist_ok=True)
                    
                save_file_name = f"{subdirectory}/{output_name}"
                
                with open(save_file_name, 'w', encoding='utf-8') as f:
                    f.write(md_context)
                print(f"Saved to: {save_file_name}")
                success_count += 1
                
            else:
                print('crawl failure: No result returned')
            
        except Exception as e:
            print(f'-----ERROR-----: {e}')
        
    
#scrape_all_suburl()
#scrape_suburl_context()
#scrape_single_webpage()