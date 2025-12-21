import re
import os

def clean_links_keep_brackets(file_paths):
    """
    清理Markdown链接，保留[]符号
    处理格式: [文字](链接 "标题") -> [文字]
    """
    for file_path in file_paths:
        try:
            with open(file_path, 'r', encoding='utf-8') as f:
                content = f.read()
            # 处理 [](链接 "标题")[文字] 格式 -> 保留 [文字]
            content = re.sub(r'\[\]\([^)]+"[^"]*"\)\[([^\]]+)\]', r'[\1]', content)
            
            # 处理 [\[交易 *\]](链接) 格式 -> 完全删除
            content = re.sub(r'\[\\\[交易 \d+\\\]\]\([^)]+\)', '', content)
            
            # 处理带标题的链接 [文字](链接 "标题") -> [文字]
            pattern = r'\[([^\]]+)\]\([^)]+"[^"]*"\)'
            content = re.sub(pattern, r'[\1]', content)
            
            # 处理普通链接 [文字](链接) -> [文字]
            pattern2 = r'\[([^\]]+)\]\([^)]+\)'
            content = re.sub(pattern2, r'[\1]', content)
            
            # ① 去除 ![](https://zh.minecraft.wiki/images/Information_icon.svg?eefcf)
            content = re.sub(r'!\[\]\(https://zh\.minecraft\.wiki/images/Information_icon\.svg[^)]*\)', '', content)
            
            # 修正：去除 ## 标题[ [编辑] | [编辑源代码]] -> 保留 ## 标题
            content = re.sub(r'(#+ [^\[]+)\[ \[编辑\] \| \[编辑源代码\]\]', r'\1', content)
            
            # ③ 去除 [![]](https://zh.minecraft.wiki/w/File:*.png) 图片格式
            content = re.sub(r'\[\!\[\]\]\(https://zh\.minecraft\.wiki/w/File:[^)]+\.png\)', '', content)
            
            # ④ 去除 [![]](https://zh.minecraft.wiki/w/File:*.gif) GIF格式
            content = re.sub(r'\[\!\[\]\]\(https://zh\.minecraft\.wiki/w/File:[^)]+\.gif\)', '', content)
            
            # ⑤ 处理 [![]](链接 "标题")[文字] -> 保留 [文字]
            content = re.sub(r'\[\!\[\]\]\([^)]+"[^"]*"\)\[([^\]]+)\]', r'[\1]', content)
            content = re.sub(r'\[\!\[\]\]\([^)]+\)\[([^\]]+)\]', r'[\1]', content)
            
            #处理 [文字][\[交易 *\]](链接) 格式
            content = re.sub(r'\[([^\]]+)\]\[\\\[交易 \d+\\\]\]\([^)]+\)', r'[\1]', content)
            
            # 处理 [\[注 *\]](链接) 格式 -> 完全删除
            content = re.sub(r'\[\\\[注\s*\d+\\\]\]\([^)]+\)', '', content)
            
            # ⑥ 去除未知图片格式 ![任意文本]
            content = re.sub(r'!\[[^\]]*\]', '', content)
            
            output_path = file_path.replace('.md', '_clean.md')
            with open(output_path, 'w', encoding='utf-8') as f:
                f.write(content)
            
            print(f"-----clean finished-----")
            print(f"save file: {output_path}")
            
        except Exception as e:
            print("LOADING WRONG:{e}")
    

if __name__ == "__main__":
    
    # mob_list = ['玩家', '悦灵', '盔甲架', '犰狳', '蝙蝠', '骆驼', '骆驼尸壳', '鸡', '鳕鱼', '铜傀儡', '牛', '驴', '发光鱿鱼', '快乐恶魂', '马', '哞菇', '骡', '鹦鹉', '猪', '兔子', '鲑鱼', '绵羊', '骷髅马', '嗅探兽', '鱿鱼', '炽足兽', '蝌蚪', '热带鱼', '海龟', '流浪商人', '僵尸马', '河豚', '山羊', '村民', '美西螈', '猫', '青蛙', '豹猫', '雪傀儡', '蜜蜂', '海豚', '狐狸', '铁傀儡', '羊驼', '鹦鹉螺', '熊猫', '北极熊', '行商羊驼', '狼', '僵尸鹦鹉螺', '烈焰人', '沼骸', '旋风人', '苦力怕', '远古守卫者', '末影螨', '唤魔者', '恶魂', '守卫者', '疣猪兽', '尸壳', '岩浆怪', '焦骸', '幻翼', '猪灵蛮兵', '掠夺者', '劫掠兽', '潜影贝', '蠹虫', '骷髅', '史莱姆', '流浪者', '恼鬼', '卫道士', '监守者', '女巫', '凋灵骷髅', '僵尸疣猪兽', '僵尸', '僵尸村民', '嘎枝', '溺尸', '末影人', '猪灵', '蜘蛛', '洞穴蜘蛛', '僵尸猪灵', '凋灵', '末影龙']
    # with open("waiting_clean_md.txt", "w", encoding="utf-8") as f:
    #     for mob_name in mob_list:
    #         path = f"../output/mob/mob_all/{mob_name}/{mob_name}.md"
    #         f.write(path + "\n")

    print("\n" + "="*50 + "\n")
    with open("../txt/waiting_clean_md.txt", "r", encoding="utf-8") as f:
        input_file = [line.strip() for line in f.readlines() if line.strip()]
    print(input_file)
    clean_links_keep_brackets(input_file)