<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>简历预览</title>
    <style>
        body {
            font-family: SimSun;
        }

        .resume-header {
            overflow: hidden;
        }

        .resume-header .resume-header-left {
            float: left;
        }

        .resume-header .resume-header-right {
            width: 120px;
            float: right;
            text-align: right;
        }

        .jobTitle {
            margin-bottom: 30px;
        }

        .addition {
            padding: 20px;
        }

        .addition img {
            width: 100%;
        }

        .wordBreak {
            word-break: break-all;
            line-height: 30px;
        }

        .ItemDiv {
            margin-bottom: 25px;
        }

        .ItemDiv .oneDiv {
            line-height: 30px;
            margin: 0 auto 15px;
            background: #f0faff;
        }
    </style>
</head>
<body>
<#if resume??>
    <!--简历预览-->
    <div>
        <!--上部基本信息-->
        <div class="resume-header">
            <#if resume.baseInfo??>
                <p><#if jobName??>
                        <span>投递职位：${jobName!}</span>
                    </#if>
                </p>
                <div class="resume-header-left">
                    <h2>${resume.baseInfo.trueName!}</h2>
                    <p>
                        <span>${resume.baseInfo.genderName!}</span>
                        <em>|</em><span>${resume.baseInfo.age!}岁</span>
                        <em>|</em><span>${resume.baseInfo.workTimeName}工作经验</span>
                    </p>
                    <p>
                        <span>电话：${mobile!}</span><em>|</em><span>邮箱：${email!}</span>
                    </p>

                    <p>
                        <#if resume.baseInfo.positionalTitleName??><span>
                            ${resume.baseInfo.positionalTitleName!} </span></#if>
                        <#if resume.baseInfo.qualificationCertificateStatusName??><span><em>|</em>
                            ${resume.baseInfo.qualificationCertificateStatusName!} </span></#if>
                        <#if resume.baseInfo.languageGrade??><span><em>|</em>
                            英语: ${resume.baseInfo.languageGrade!} </span></#if>
                        <#if resume.baseInfo.nationalityName??><span><em>|</em>
                            ${resume.baseInfo.nationalityName!} </span></#if>
                        <#if resume.baseInfo.politicalStatusName??><span><em>|</em>
                            ${resume.baseInfo.politicalStatusName!} </span></#if>
                        <#if resume.baseInfo.maritalStatusName??><span><em>|</em>
                            ${resume.baseInfo.maritalStatusName!} </span></#if>
                    </p>

                    <p>
                        <span>国籍${resume.baseInfo.nationalityName!}</span>
                        <#if resume.baseInfo.livePlaceProvinceName??><em>|</em><span>
                            现居${resume.baseInfo.livePlaceProvinceName!}${resume.baseInfo.livePlaceCityName!}${resume.baseInfo.livePlaceCountyName!}</span></#if>
                        <#if resume.baseInfo.residencePlaceName??><em>|</em><span>
                            户籍${resume.baseInfo.residencePlaceName!}</span></#if>
                    </p>
                </div>
                <div class="resume-header-right">
                    <img src="${profilePhotoBase64!}" alt="头像" style="width: 120px; height:120px;"/>
                </div>
            </#if>
        </div>
    </div>

    <div>
        <!--求职意向-->
        <div class="jobIntent">
            <div class="IntentItem">
                <h2 class="jobTitle">
                    <span>求职意向</span>
                </h2>
                <p>
                    <font>意向职位：</font>
                    <em></em>
                    <span><#if resume.intention??>${resume.intention.intentionalJobName!}</#if></span>
                </p>
                <p>
                    <font>自我评价：</font>
                    <em></em>
                    <span class="wordBreak">
				                <#if resume.intention??>${resume.intention.selfEvaluation?replace("\r\n","<br></br>")}</#if>
                            </span>
                </p>
            </div>
        </div>

        <!--教育经历-->
        <div class="eduExperience">
            <div class="eduExperienceItem">
                <h2 class="jobTitle">
                    <span>教育经历</span>
                </h2>
                <div>
                    <#if resume.educationList??>
                        <#list resume.educationList as education>
                            <div class="ItemDiv">
                                <div class="oneDiv">
                                    <span>${(education.startDate?string('yyyy-MM'))!} 至 ${(education.endDate?string('yyyy-MM'))!}</span>
                                    <em>|</em><span>${education.schoolName!}</span>
                                    <em>|</em><span>${education.professionalName!}</span>
                                    <em>|</em><span>${education.educationName!}</span>
                                </div>
                            </div>
                        </#list>
                    </#if>
                </div>
            </div>
        </div>

        <!--工作/实习经历-->
        <div class="jobExperience">
            <div class="experienceItem">
                <h2 class="jobTitle">
                    <span>工作/实习经历</span>
                </h2>
                <div>
                    <#if resume.workList??>
                        <#list resume.workList as work>
                            <div class="ItemDiv">
                                <div class="oneDiv">
                                    <span>${(work.takeOfficeStartDate?string('yyyy-MM'))!} 至 ${(work.takeOfficeEndDate?string('yyyy-MM'))!}</span>
                                    <#if work.unitName??><em>|</em><span>${work.unitName!}</span></#if>
                                    <#if work.department??><em>|</em><span>${work.department!}</span></#if>
                                    <#if work.jobTitle??><em>|</em><span>${work.jobTitle!}</span></#if>
                                </div>
                                <p><span class="wordBreak">${work.workDescribe?replace("\r\n","<br></br>")}</span></p>
                            </div>
                        </#list>
                    </#if>
                </div>
            </div>
        </div>

        <!--规培经历-->
        <div>
            <div>
                <h2 class="jobTitle">
                    <span>规培经历</span>
                </h2>
                <div>
                    <#if resume.training??>
                        <#if resume.training.trainingStartDate??>
                            <div class="ItemDiv">
                                <div class="oneDiv">
                                    <span>${(resume.training.trainingStartDate?string('yyyy-MM'))!} 至 ${(resume.baseInfo.trainingEndDate?string('yyyy-MM'))!}</span>
                                    <span>${resume.training.trainingBases!}</span>
                                    <span>${resume.training.trainingMajor!}</span>
                                </div>
                            </div>
                        </#if>
                    </#if>
                </div>
            </div>
        </div>

        <!--专业技能-->
        <div>
            <div>
                <h2 class="jobTitle">
                    <span>专业技能</span>
                </h2>
            </div>
            <div class="wordBreak">
                <#if resume.professionalSkills??>${resume.professionalSkills?replace("\r\n","<br></br>")}</#if>
            </div>
        </div>

        <!--科研能力-->
        <div>
            <div>
                <h2 class="jobTitle">
                    <span>科研能力</span>
                </h2>
            </div>
            <div class="wordBreak">
                <#if resume.researchAbility??>${resume.researchAbility?replace("\r\n","<br></br>")}</#if>
            </div>
        </div>
    </div>
</#if>
</body>
</html>
