package com.aiknowledge.cards.config;

import com.aiknowledge.cards.model.KnowledgeCard;
import com.aiknowledge.cards.model.Link;
import com.aiknowledge.cards.repository.KnowledgeCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 数据初始化组件
 * 在应用启动时初始化10条AI知识内容
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private KnowledgeCardRepository knowledgeCardRepository;

    @Override
    public void run(String... args) throws Exception {
        // 检查数据库是否已有数据，避免重复初始化
        if (knowledgeCardRepository.count() == 0) {
            initializeKnowledgeCards();
        }
    }

    private void initializeKnowledgeCards() {
        // 原理类别 - 3条
        createPrincipleCards();
        
        // 行业前沿类别 - 4条
        createIndustryFrontierCards();
        
        // 新产品发布类别 - 3条
        createNewProductCards();
    }

    private void createPrincipleCards() {
        // 1. 机器学习基础
        KnowledgeCard card1 = new KnowledgeCard(
            "机器学习基础原理",
            "机器学习是人工智能的核心分支，通过算法让计算机从数据中学习模式和规律。它包括监督学习、无监督学习和强化学习三大类型。监督学习使用标记数据训练模型，如分类和回归问题；无监督学习从未标记数据中发现隐藏结构，如聚类分析；强化学习通过与环境交互获得奖励信号来优化决策策略。",
            "原理"
        );
        card1.addLink(new Link("机器学习入门教程", "https://www.coursera.org/learn/machine-learning", "斯坦福大学Andrew Ng教授的经典机器学习课程"));
        card1.addLink(new Link("Scikit-learn官方文档", "https://scikit-learn.org/", "Python机器学习库的完整文档和示例"));
        knowledgeCardRepository.save(card1);

        // 2. 神经网络原理
        KnowledgeCard card2 = new KnowledgeCard(
            "神经网络工作原理",
            "神经网络模拟人脑神经元的工作方式，由输入层、隐藏层和输出层组成。每个神经元接收输入信号，通过激活函数处理后传递给下一层。网络通过反向传播算法调整权重和偏置，最小化预测误差。深度神经网络具有多个隐藏层，能够学习复杂的非线性映射关系，在图像识别、自然语言处理等领域表现出色。",
            "原理"
        );
        card2.addLink(new Link("神经网络可视化", "https://playground.tensorflow.org/", "TensorFlow提供的交互式神经网络学习工具"));
        card2.addLink(new Link("深度学习花书", "https://www.deeplearningbook.org/", "Ian Goodfellow等著的深度学习权威教材"));
        knowledgeCardRepository.save(card2);

        // 3. 深度学习概念
        KnowledgeCard card3 = new KnowledgeCard(
            "深度学习核心概念",
            "深度学习是机器学习的子集，使用多层神经网络自动学习数据的层次化特征表示。关键概念包括：卷积神经网络(CNN)用于图像处理，循环神经网络(RNN)处理序列数据，Transformer架构革命性地改进了自然语言处理。深度学习的成功依赖于大数据、强大的计算能力和优化的算法，如Adam优化器、批量归一化等技术。",
            "原理"
        );
        card3.addLink(new Link("PyTorch教程", "https://pytorch.org/tutorials/", "Facebook开源的深度学习框架教程"));
        card3.addLink(new Link("Papers With Code", "https://paperswithcode.com/", "最新深度学习论文和代码实现"));
        knowledgeCardRepository.save(card3);
    }

    private void createIndustryFrontierCards() {
        // 4. 大语言模型发展
        KnowledgeCard card4 = new KnowledgeCard(
            "大语言模型技术前沿",
            "大语言模型(LLM)如GPT-4、Claude、Gemini等正在重塑AI应用格局。这些模型通过Transformer架构和大规模预训练，展现出强大的文本理解和生成能力。最新发展包括多模态融合、推理能力增强、参数效率优化等。模型规模从数十亿到万亿参数不等，训练成本和计算需求持续增长，同时涌现出更多专业化和轻量化的模型变体。",
            "行业前沿"
        );
        card4.addLink(new Link("OpenAI研究博客", "https://openai.com/research/", "OpenAI最新研究成果和技术进展"));
        card4.addLink(new Link("Hugging Face模型库", "https://huggingface.co/models", "开源大语言模型集合平台"));
        knowledgeCardRepository.save(card4);

        // 5. AI芯片技术
        KnowledgeCard card5 = new KnowledgeCard(
            "AI专用芯片发展趋势",
            "AI芯片是支撑人工智能计算的硬件基础，包括GPU、TPU、NPU等专用处理器。NVIDIA的H100、A100系列GPU在训练大模型方面占据主导地位。谷歌的TPU专为机器学习优化，提供高效的矩阵运算能力。新兴的神经形态芯片模拟大脑结构，追求更低功耗和更高效率。边缘AI芯片如苹果的Neural Engine、高通的Hexagon DSP等，让移动设备具备强大的本地AI处理能力。",
            "行业前沿"
        );
        card5.addLink(new Link("NVIDIA AI平台", "https://www.nvidia.com/en-us/ai/", "NVIDIA人工智能解决方案和产品"));
        card5.addLink(new Link("谷歌TPU介绍", "https://cloud.google.com/tpu", "谷歌张量处理单元技术详解"));
        knowledgeCardRepository.save(card5);

        // 6. 自动驾驶技术
        KnowledgeCard card6 = new KnowledgeCard(
            "自动驾驶AI技术突破",
            "自动驾驶技术正从L2级辅助驾驶向L4/L5级完全自动驾驶演进。核心技术包括计算机视觉、激光雷达融合、高精度地图、路径规划算法等。特斯拉的FSD(Full Self-Driving)采用纯视觉方案，Waymo使用多传感器融合，百度Apollo、小鹏NGP等在城市道路场景取得重要进展。端到端神经网络、Transformer在感知和决策中的应用，以及仿真测试技术的完善，正在加速自动驾驶的商业化进程。",
            "行业前沿"
        );
        card6.addLink(new Link("Waymo技术博客", "https://blog.waymo.com/", "Waymo自动驾驶技术分享"));
        card6.addLink(new Link("Apollo开放平台", "https://apollo.auto/", "百度Apollo自动驾驶开源项目"));
        knowledgeCardRepository.save(card6);

        // 7. AI在医疗领域应用
        KnowledgeCard card7 = new KnowledgeCard(
            "AI医疗诊断技术前沿",
            "人工智能在医疗领域展现出巨大潜力，特别是在医学影像诊断、药物发现、个性化治疗等方面。深度学习算法在X光、CT、MRI图像分析中达到专家级水平，能够早期发现癌症、心血管疾病等。AI辅助药物设计大幅缩短新药研发周期，AlphaFold在蛋白质结构预测上的突破为生物医学研究开辟新路径。数字疗法、远程医疗、智能手术机器人等应用正在改变传统医疗服务模式。",
            "行业前沿"
        );
        card7.addLink(new Link("DeepMind健康", "https://www.deepmind.com/research/highlighted-research/alphafold", "DeepMind在医疗AI领域的研究成果"));
        card7.addLink(new Link("FDA AI医疗器械", "https://www.fda.gov/medical-devices/software-medical-device-samd/artificial-intelligence-and-machine-learning-aiml-enabled-medical-devices", "美国FDA批准的AI医疗设备列表"));
        knowledgeCardRepository.save(card7);
    }

    private void createNewProductCards() {
        // 8. ChatGPT和GPT-4
        KnowledgeCard card8 = new KnowledgeCard(
            "ChatGPT革命性对话AI",
            "OpenAI发布的ChatGPT基于GPT-3.5和GPT-4模型，通过人类反馈强化学习(RLHF)技术优化，展现出前所未有的对话能力和通用性。GPT-4支持多模态输入，能够理解图像和文本，在编程、写作、分析、创意等任务中表现卓越。ChatGPT Plus订阅服务提供更快响应和优先访问，GPT-4 API让开发者能够构建各种AI应用。这款产品的成功引发了全球AI竞赛，推动了整个行业的快速发展。",
            "新产品发布"
        );
        card8.addLink(new Link("ChatGPT官网", "https://chat.openai.com/", "OpenAI ChatGPT官方网站"));
        card8.addLink(new Link("GPT-4技术报告", "https://arxiv.org/abs/2303.08774", "GPT-4官方技术论文"));
        knowledgeCardRepository.save(card8);

        // 9. GitHub Copilot
        KnowledgeCard card9 = new KnowledgeCard(
            "GitHub Copilot AI编程助手",
            "GitHub Copilot是由GitHub和OpenAI合作开发的AI编程助手，基于Codex模型训练，能够根据注释和代码上下文自动生成代码建议。支持数十种编程语言，集成在VS Code、JetBrains IDE等主流开发环境中。Copilot Chat功能提供对话式编程体验，帮助开发者解释代码、修复bug、优化性能。GitHub Copilot X进一步扩展功能，包括PR描述生成、文档编写等，正在重新定义软件开发流程。",
            "新产品发布"
        );
        card9.addLink(new Link("GitHub Copilot", "https://github.com/features/copilot", "GitHub Copilot官方产品页面"));
        card9.addLink(new Link("Copilot使用指南", "https://docs.github.com/en/copilot", "GitHub Copilot官方使用文档"));
        knowledgeCardRepository.save(card9);

        // 10. Midjourney AI绘画
        KnowledgeCard card10 = new KnowledgeCard(
            "Midjourney AI艺术创作平台",
            "Midjourney是领先的AI图像生成平台，通过Discord机器人提供服务，用户只需输入文本描述即可生成高质量的艺术作品。基于扩散模型技术，Midjourney在艺术风格、细节表现、创意构图方面表现出色，广泛应用于概念设计、插画创作、营销素材制作等领域。V5版本大幅提升了图像质量和文本理解能力，支持更复杂的提示词和风格控制，成为创意工作者的重要工具。",
            "新产品发布"
        );
        card10.addLink(new Link("Midjourney官网", "https://www.midjourney.com/", "Midjourney AI绘画平台"));
        card10.addLink(new Link("Midjourney用户指南", "https://docs.midjourney.com/", "Midjourney使用教程和提示词指南"));
        knowledgeCardRepository.save(card10);
    }
}