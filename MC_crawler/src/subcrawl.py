import re
import mc_crawl
def extract_mob_links(input_file="output/mob/mob.md", output_file="output/mob/mob_suburl.md"):
    """从生物主页面MD文档中提取所有生物子链接"""
    
    try:
        with open(input_file, 'r', encoding='utf-8') as f:
            content = f.read()
        
        # 正则表达式匹配 [生物名称](链接 "生物名称") 格式
        pattern = r'\[([^\]]+)\]\(([^)]+)\s+"([^"]+)"\)'
        matches = re.findall(pattern, content)
        
        # 过滤出有效的生物链接（可以根据需要调整条件）
        mob_links = []
        for name, url, title in matches:
            # 可以根据需要添加过滤条件，比如只保留wiki链接等
            if name == title:  # 确保名称和标题一致
                mob_links.append((name, url))
        
        # 保存到文件
        with open(output_file, 'w', encoding='utf-8') as f:
            for name, url in mob_links:
                f.write(f"{url} #{name}\n")
        
        print(f"成功提取 {len(mob_links)} 个生物链接到 {output_file}")
        return mob_links
        
    except Exception as e:
        print(f"提取链接时出错: {e}")
        return []

def read_mob_suburls(file_path="output/mob/mob_suburl.md"):

    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            lines = [line.strip() for line in f.readlines() if line.strip()]
        
        mob_urls = []
        urls = []
        names = []
        for line in lines:
            if ' #' in line:
                url, name = line.split(' #', 1)
                mob_urls.append((name.strip(), url.strip()))
                urls.append(url.strip())      # 添加到url列表
                names.append(name.strip())    # 添加到name列表
                
         # 分别保存到两个txt文件
        with open("output/mob/mob_urls.txt", 'w', encoding='utf-8') as f:
            for url in urls:
                f.write(url + '\n')
        
        with open("output/mob/mob_names.txt", 'w', encoding='utf-8') as f:
            for name in names:
                f.write(name + '\n')
        
        print(f"成功读取 {len(mob_urls)} 个生物链接")
        return mob_urls
        
    except Exception as e:
        print(f"读取子链接文件时出错: {e}")
        return []
    # 第一步：从主页面提取所有生物子链接
if __name__ == "__main__":
    # 提取链接
    #mob_links = extract_mob_links()
    
    #读取链接并保存txt
    #mob_urls = read_mob_suburls()
    # for name, url in mob_urls:
    #     print(f"生物: {name}, 链接: {url}")
    url = "../output/mob/mob_suburls.txt"
    name = "../output/mob/mob_names.txt"
    mc_crawl.scrape_single_webpage(url,name)
    
    